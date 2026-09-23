

#ifndef KPI_KERN_CALLOUT_H
#define KPI_KERN_CALLOUT_H

#ifdef KERNEL

#define MA_SMA_SAMPLES	10			

#define	KCO_MA_F_SMA		0x00000001	
#define	KCO_MA_F_WMA		0x00000002	
#define	KCO_MA_F_NEEDS_INIT	0x80000000	

struct kco_moving_average {
	int		ma_flags;		
	uint64_t	ma_sma;			
	uint64_t	ma_old_sma;		
	uint64_t	ma_sma_samples[MA_SMA_SAMPLES];	
	int32_t		ma_sma_threshold;	
	int		ma_sma_trigger_count;	
	uint64_t	ma_wma;			
	uint64_t	ma_old_wma;		
	int		ma_wma_weight;		
	int32_t		ma_wma_threshold;	
	int		ma_wma_trigger_count;	
};

__BEGIN_DECLS
int kco_ma_addsample(struct kco_moving_average *map, uint64_t sample_time);
void kco_ma_init(struct kco_moving_average *map, int32_t threshold, int kind);
int kco_ma_info(struct kco_moving_average *map, int kind, uint64_t *averagep, uint64_t *old_averagep, int32_t *thresholdp, int *countp);
__END_DECLS

#endif 

#endif 
