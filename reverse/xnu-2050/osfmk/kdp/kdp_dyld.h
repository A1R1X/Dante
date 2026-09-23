

struct user32_dyld_uuid_info {
	user32_addr_t	imageLoadAddress;	
	uuid_t			imageUUID;			
};

struct user64_dyld_uuid_info {
	user64_addr_t	imageLoadAddress;	
	uuid_t			imageUUID;			
};

struct user32_dyld_image_info {
	user32_addr_t	imageLoadAddress;	
	user32_addr_t	imageFilePath;		
	user32_ulong_t	imageFileModDate;	
};

struct user64_dyld_image_info {
	user64_addr_t	imageLoadAddress;	
	user64_addr_t	imageFilePath;		
	user64_ulong_t	imageFileModDate;	
};

typedef uint8_t bool;

struct user32_dyld_all_image_infos {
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
	user32_addr_t				dyldAllImageInfosAddress;
};

struct user64_dyld_all_image_infos {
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
	user64_addr_t				dyldAllImageInfosAddress;
};
