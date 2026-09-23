

#include <string.h>		
#include <stdint.h>		
#include <sys/kern_callout.h>

void
kco_ma_init(struct kco_moving_average *map, int32_t threshold, int kind)
{
	memset(map, 0, sizeof(*map));

	
	map->ma_flags |= KCO_MA_F_NEEDS_INIT;

	
	map->ma_flags |= kind;

	
	map->ma_sma_threshold = threshold;
	map->ma_wma_threshold = threshold;
}

int
kco_ma_info(struct kco_moving_average *map, int kind, uint64_t *averagep, uint64_t *old_averagep, int32_t *thresholdp, int *countp)
{
	uint64_t	average;
	uint64_t	old_average;
	int32_t		threshold;
	int		count;

	
	if (!(map->ma_flags & kind) || (map->ma_flags & KCO_MA_F_NEEDS_INIT))
		return(0);

	switch(kind) {
	case KCO_MA_F_SMA:
		average = map->ma_sma;
		old_average = map->ma_old_sma;
		threshold = map->ma_sma_threshold;
		count = map->ma_sma_trigger_count;
		break;

	case KCO_MA_F_WMA:
		average = map->ma_wma;
		old_average = map->ma_old_wma;
		threshold = map->ma_wma_threshold;
		count = map->ma_wma_trigger_count;
		break;

	default:
		

		return(0);
	}

	if (averagep != NULL)
		*averagep = average;
	if (old_averagep != NULL)
		*old_averagep = old_average;
	if (thresholdp != NULL)
		*thresholdp = threshold;
	if (countp != NULL)
		*countp = count;

	return(1);
}

int
kco_ma_addsample(struct kco_moving_average *map, uint64_t sample_time)
{
	int	triggered = 0;
	int	do_init = (map->ma_flags & KCO_MA_F_NEEDS_INIT);

	

	if (map->ma_flags & KCO_MA_F_SMA) {
		map->ma_old_sma = map->ma_sma;

		map->ma_sma = ((map->ma_sma * MA_SMA_SAMPLES) - map->ma_sma_samples[0] + sample_time) / MA_SMA_SAMPLES;
		memmove(&map->ma_sma_samples[1], &map->ma_sma_samples[0], sizeof(map->ma_sma_samples[0]) *(MA_SMA_SAMPLES - 1));
		map->ma_sma_samples[0] = sample_time;
		

		if (map->ma_sma_samples[MA_SMA_SAMPLES-1] && ((int)((map->ma_sma * 100) / map->ma_old_sma)) > map->ma_sma_threshold) {
			triggered |= KCO_MA_F_SMA;
			map->ma_sma_trigger_count++;
		}
	}

	

	if (map->ma_flags & KCO_MA_F_WMA) {
		map->ma_old_wma = map->ma_wma;

		
		if (do_init)
			map->ma_old_wma = sample_time;

		map->ma_wma = ((((map->ma_wma * 90) + sample_time * ((100*2) - 90))/100) / 2);

		

		if (((int)(((map->ma_wma * 100) / map->ma_old_wma))) > map->ma_wma_threshold) {
			triggered |= KCO_MA_F_WMA;
			map->ma_wma_trigger_count++;
		}
	}

	if (do_init)
		map->ma_flags &= ~KCO_MA_F_NEEDS_INIT;

	return (triggered);
}
