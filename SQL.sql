CREATE TABLE `bot_settings` (
	`key` VARCHAR(100) NOT NULL COLLATE 'latin1_swedish_ci',
	`value` VARCHAR(512) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	PRIMARY KEY (`key`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=MyISAM
ROW_FORMAT=DYNAMIC
;

CREATE TABLE `bot_texts` (
	`key` VARCHAR(100) NOT NULL COLLATE 'latin1_swedish_ci',
	`value` VARCHAR(4096) NOT NULL COLLATE 'latin1_swedish_ci',
	PRIMARY KEY (`key`) USING BTREE
)
COLLATE='latin1_swedish_ci'
ENGINE=MyISAM
ROW_FORMAT=DYNAMIC
;
