create table if not exists file_net_jobs_for_the_day(
job_id bigint not null,
job_config_id bigint null,
execution_string varchar(255) null,
start_time varchar(255) null,
end_time varchar(255) null,
total_documents_processed bigint null,
success_count bigint null,
failure_count bigint null,
status varchar(255) null,
error_log varchar(255) null,
constraint file_net_jobs_for_the_day_pk primary key(job_id));