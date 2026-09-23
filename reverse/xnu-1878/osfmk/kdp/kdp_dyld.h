

struct dyld_uuid_info {
	user32_addr_t	imageLoadAddress;	
	uuid_t			imageUUID;			
};

struct dyld_uuid_info64 {
	user64_addr_t	imageLoadAddress;	
	uuid_t			imageUUID;			
};

typedef uint8_t bool;

struct dyld_all_image_infos {
	uint32_t					version;
	uint32_t					infoArrayCount;
	user32_addr_t				infoArray;
	user32_addr_t				notification;
	bool						processDetachedFromSharedRegion;
	bool						libSystemInitialized;
	user32_addr_t				dyldImageLoadAddress;
	user32_addr_t				jitInfo;
	user32_addr_t				dyldVersion;
	user32_addr_t				errorMessage;
	user32_addr_t				terminationFlags;
	user32_addr_t				coreSymbolicationShmPage;
	user32_addr_t				systemOrderFlag;
	user32_size_t				uuidArrayCount; 
	user32_addr_t				uuidArray;
};

struct dyld_all_image_infos64 {
	uint32_t					version;
	uint32_t					infoArrayCount;
	user64_addr_t				infoArray;
	user64_addr_t				notification;
	bool						processDetachedFromSharedRegion;
	bool						libSystemInitialized;
	user64_addr_t				dyldImageLoadAddress;
	user64_addr_t				jitInfo;
	user64_addr_t				dyldVersion;
	user64_addr_t				errorMessage;
	user64_addr_t				terminationFlags;
	user64_addr_t				coreSymbolicationShmPage;
	user64_addr_t				systemOrderFlag;
	user64_size_t				uuidArrayCount; 
	user64_addr_t				uuidArray;
};