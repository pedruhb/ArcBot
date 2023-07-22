CREATE TABLE `bot_catalog_roles` (
  `id` int(11) NOT NULL COMMENT 'ID TO CUSTOMPARAMS',
  `name` varchar(11) NOT NULL COMMENT 'NAME TO REFERENCE',
  `role_id` bigint(20) UNSIGNED NOT NULL DEFAULT 0 COMMENT 'DISCORD ROLE HERE',
  `required_effect` int(11) NOT NULL DEFAULT 0 COMMENT 'IF USER NEEDS A EFFECT TO GET THAT ROLE'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE `bot_settings` (
	`key` VARCHAR(100) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`value` VARCHAR(512) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	PRIMARY KEY (`key`) USING BTREE
)
COLLATE='utf8mb4_unicode_ci'
ENGINE=MyISAM
ROW_FORMAT=DYNAMIC
;

CREATE TABLE `bot_texts` (
	`key` VARCHAR(100) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`value` VARCHAR(4096) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	PRIMARY KEY (`key`) USING BTREE
)
COLLATE='utf8mb4_unicode_ci'
ENGINE=MyISAM
ROW_FORMAT=DYNAMIC
;

CREATE TABLE `bot_permissions` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='utf8_general_ci'
ENGINE=InnoDB
ROW_FORMAT=DYNAMIC
;

CREATE TABLE IF NOT EXISTS `bot_activity` (
  `type` enum('streaming','listening','watching','competing','playing') DEFAULT 'playing',
  `text` varchar(256) DEFAULT 'ArcBOT by PHB & BrenoEpic'
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
INSERT INTO `bot_activity` (`type`, `text`) VALUES
	('playing', 'playing'),
	('streaming', 'streaming'),
	('listening', 'listening'),
	('watching', 'watching'),
	('competing', 'competing');
	
CREATE TABLE `bot_wordfilter` (
	`id` INT(11) NOT NULL AUTO_INCREMENT,
	`word` VARCHAR(512) NOT NULL COLLATE 'utf8mb4_unicode_ci',
	`hide` enum('0','1') DEFAULT '1',
	`mute` enum('0','1') DEFAULT '1',
	PRIMARY KEY (`id`) USING BTREE
)
COLLATE='utf8mb4_unicode_ci'
ENGINE=MyISAM
ROW_FORMAT=DYNAMIC
;

ALTER TABLE `users` ADD COLUMN `discord` VARCHAR(100) NULL DEFAULT NULL AFTER `secret_key`;