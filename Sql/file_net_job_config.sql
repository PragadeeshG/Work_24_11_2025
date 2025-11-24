create table if not exists file_net_job_config(
job_config_id bigint not null,
job_name varchar(255) null,
description varchar(255) null,
repository_name varchar(255) null,
object_store varchar(255) null,
document_class varchar(255) null,
scheduled_cron varchar(255) null,
is_active char null,
retry_count bigint null,
notification_email varchar(255) null,
created_by varchar(255) null,
constraint file_net_job_config_pk primary key(job_config_id));