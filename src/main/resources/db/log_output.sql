CREATE TABLE PQR031 (
	id bigint identity(1, 1) NOT NULL,
	created_at datetime2(6) NULL,
	[level] varchar(255) NULL,
	logger varchar(255) NULL,
	message varchar(255) NULL,
	CONSTRAINT PK_PQR031 PRIMARY KEY (id)
);