create table if not exists auto_flow_group_info (
  "uuid" varchar(64) not null,
  "name" varchar(200) not null,
  "group_type" int2 not null,
  "sort_index" int2 not null,
  "create_by" varchar(64) not null,
  "create_time" timestamp(6) not null,
  primary key ("uuid")
);
comment on column auto_flow_group_info."uuid" is '主键';
comment on column auto_flow_group_info."name" is '名称';
comment on column auto_flow_group_info."group_type" is '类型 0节点 1api接口 3全局参数';
comment on column auto_flow_group_info."sort_index" is '排序号';
comment on column auto_flow_group_info."create_by" is '创建人';
comment on column auto_flow_group_info."create_time" is '创建时间';
comment on table auto_flow_group_info is '组信息';

create table if not exists auto_flow_node_info (
  "uuid" varchar(64) not null,
  "node_name" varchar(500) not null,
  "node_code" varchar(300) not null,
  "node_ico_id" text not null,
  "group_id" varchar(64) not null,
  "sort_index" int4 not null,
  "language_type" int2 not null,
  "node_script" text,
  "node_desc" text,
  "create_by" varchar(500) not null,
  "create_time" timestamp(6) not null,
  "whether_enable" int2 not null,
  primary key ("uuid")
);
comment on column auto_flow_node_info."uuid" is '主键';
comment on column auto_flow_node_info."node_name" is '节点名称';
comment on column auto_flow_node_info."node_code" is '节点编码';
comment on column auto_flow_node_info."node_ico_id" is '图标id';
comment on column auto_flow_node_info."group_id" is '分组id';
comment on column auto_flow_node_info."sort_index" is '排序号';
comment on column auto_flow_node_info."language_type" is '语言类型 0js 1java 2python';
comment on column auto_flow_node_info."node_script" is '节点源码';
comment on column auto_flow_node_info."node_desc" is '节点描述';
comment on column auto_flow_node_info."create_by" is '创建人';
comment on column auto_flow_node_info."create_time" is '创建时间';
comment on column auto_flow_node_info."whether_enable" is '是否启用 1启用 0未启用';
comment on table auto_flow_node_info is '节点信息';

create table if not exists auto_flow_node_params (
    "uuid" varchar(64) not null,
    "node_id" varchar(64) not null,
    "param_code" varchar(300) not null,
    "param_type" int2 not null,
    "date_type" int2 not null,
    "need_value" int2 not null,
    "param_desc" text,
    primary key ("uuid")
);
comment on column auto_flow_node_params."uuid" is '主键';
comment on column auto_flow_node_params."node_id" is '节点 id';
comment on column auto_flow_node_params."param_code" is '参数编码';
comment on column auto_flow_node_params."param_type" is '类型 0输入参数 1输出参数';
comment on column auto_flow_node_params."date_type" is '数据类型';
comment on column auto_flow_node_params."need_value" is '是否必填';
comment on column auto_flow_node_params."param_desc" is '节点描述';
comment on table auto_flow_node_params is '节点参数信息';

create table if not exists auto_flow_api_info (
    "uuid" varchar(64) not null,
    "api_name" varchar(500) not null,
    "group_id" varchar(64) not null,
    "service_type" int2,
    "api_type" int2,
    "api_code" varchar(50),
    "api_corn" varchar(500),
    "api_corn_next_time" timestamp(6),
    "api_json" text,
    "api_desc" text,
    "api_status" int2 not null,
    "sort_index" int2,
    "create_by" varchar(64) not null,
    "create_time" timestamp(6) not null,
    primary key ("uuid")
);
comment on column auto_flow_api_info."uuid" is '主键';
comment on column auto_flow_api_info."api_name" is '接口名称';
comment on column auto_flow_api_info."group_id" is '所属分类id';
comment on column auto_flow_api_info."service_type" is '服务类型 0api 1cron';
comment on column auto_flow_api_info."api_type" is '类型 0post 1get 2delete 3put';
comment on column auto_flow_api_info."api_code" is '编码';
comment on column auto_flow_api_info."api_corn" is 'corn周期执行';
comment on column auto_flow_api_info."api_corn_next_time" is '周期执行下次执行时间';
comment on column auto_flow_api_info."api_json" is '设计json数据';
comment on column auto_flow_api_info."api_desc" is '描述';
comment on column auto_flow_api_info."api_status" is '状态 0禁用 1启用';
comment on column auto_flow_api_info."sort_index" is '排序号';
comment on column auto_flow_api_info."create_by" is '创建人';
comment on column auto_flow_api_info."create_time" is '创建时间';
comment on table auto_flow_api_info is '接口信息';

create table if not exists auto_flow_api_params (
    "uuid" varchar(64) not null,
    "api_id" varchar(64) not null,
    "param_code" varchar(300) not null,
    "param_type" int2 not null,
    "request_position" int2,
    "date_type" int2 not null,
    "need_value" int2,
    "param_desc" text,
    primary key ("uuid")
);
comment on column auto_flow_api_params."uuid" is '主键';
comment on column auto_flow_api_params."api_id" is 'api id';
comment on column auto_flow_api_params."param_code" is '参数编码';
comment on column auto_flow_api_params."param_type" is '类型 0输入参数 1输出参数';
comment on column auto_flow_api_params."request_position" is '请求参数位置 0path 1query 2body 3header';
comment on column auto_flow_api_params."date_type" is '数据类型 0数字 1字符串 2布尔 3时间 4map 5数组';
comment on column auto_flow_api_params."need_value" is '是否必填';
comment on column auto_flow_api_params."param_desc" is '描述';
comment on table auto_flow_api_params is 'api参数信息';

create table if not exists auto_flow_api_instance (
    "uuid" varchar(64) not null,
    "api_id" varchar(64) not null,
    "api_params_in" text,
    "api_params_out" text,
    "value_json" text not null,
    "log_content" text,
    "exe_start_time" timestamp(6),
    "exe_end_time" timestamp(6),
    "exe_status" int2 not null,
    "create_time" timestamp(6) not null,
    primary key ("uuid")
);
comment on column auto_flow_api_instance."uuid" is '主键';
comment on column auto_flow_api_instance."api_id" is 'api id';
comment on column auto_flow_api_instance."exe_start_time" is '开始执行时间';
comment on column auto_flow_api_instance."exe_end_time" is '结束执行时间';
comment on column auto_flow_api_instance."api_params_in" is '入参';
comment on column auto_flow_api_instance."api_params_out" is '出参';
comment on column auto_flow_api_instance."value_json" is 'json 设计信息';
comment on column auto_flow_api_instance."log_content" is '日志内容';
comment on column auto_flow_api_instance."exe_status" is '执行状态 0失败 1成功 2进行中';
comment on column auto_flow_api_instance."create_time" is '创建时间';
comment on table auto_flow_api_instance is '项目api实例';

create table if not exists auto_flow_api_instance_node (
    "uuid" varchar(64) not null,
    "api_id" varchar(64) not null,
    "api_node_id" varchar(64) not null,
    "api_instance_id" varchar(64) not null,
    "node_name" varchar(500) not null,
    "node_tag" varchar(100),
    "process_instance_id" varchar(64),
    "log_content" text,
    "node_script" text,
    "params_in" text,
    "params_out" text,
    "exe_status" int2 not null,
    "exe_start_time" timestamp(6),
    "exe_end_time" timestamp(6),
    "create_time" timestamp(6) not null,
    primary key ("uuid")
);
comment on column auto_flow_api_instance_node."uuid" is '主键';
comment on column auto_flow_api_instance_node."api_id" is 'api id';
comment on column auto_flow_api_instance_node."api_node_id" is 'api node id';
comment on column auto_flow_api_instance_node."api_instance_id" is 'api 实例 id';
comment on column auto_flow_api_instance_node."node_name" is '节点名称';
comment on column auto_flow_api_instance_node."node_tag" is '节点标签';
comment on column auto_flow_api_instance_node."process_instance_id" is '子流程实例id';
comment on column auto_flow_api_instance_node."log_content" is '日志内容';
comment on column auto_flow_api_instance_node."params_in" is '入参';
comment on column auto_flow_api_instance_node."params_out" is '出参';
comment on column auto_flow_api_instance_node."node_script" is '节点源码';
comment on column auto_flow_api_instance_node."exe_status" is '执行状态 0失败 1成功 2进行中';
comment on column auto_flow_api_instance_node."exe_start_time" is '开始执行时间';
comment on column auto_flow_api_instance_node."exe_end_time" is '结束执行时间';
comment on column auto_flow_api_instance_node."create_time" is '创建时间';
comment on table auto_flow_api_instance_node is '项目接口实例节点日志';

create table if not exists auto_flow_properties_info (
    "uuid" varchar(64) not null,
    "group_id" varchar(64) not null,
    "properties_code" varchar(300) not null,
    "properties_type" int2 not null,
    "properties_value" varchar(500) not null,
    "properties_desc" varchar(200),
    "create_time" timestamp(6) not null,
    primary key ("uuid")
);
comment on column auto_flow_properties_info."uuid" is '主键';
comment on column auto_flow_properties_info."group_id" is '所属分类id';
comment on column auto_flow_properties_info."properties_code" is '属性编码';
comment on column auto_flow_properties_info."properties_type" is '属性类型 0数字 1字符串 2布尔 3时间';
comment on column auto_flow_properties_info."properties_value" is '属性值';
comment on column auto_flow_properties_info."create_time" is '创建时间';
comment on column auto_flow_properties_info."properties_desc" is '描述';
comment on table auto_flow_properties_info is '全局参数信息';

create table if not exists auto_flow_aop_info (
    "uuid" varchar(64) not null,
    "aop_name" varchar(500) not null,
    "api_id" varchar(64) not null,
    "aop_desc" text,
    "aop_position" int2 not null,
    "aop_status" int2 not null,
    "sort_index" int2 not null,
    "create_by" varchar(64) not null,
    "create_time" timestamp(6) not null,
    primary key ("uuid")
);
comment on column auto_flow_aop_info."uuid" is '主键';
comment on column auto_flow_aop_info."aop_name" is 'aop名称';
comment on column auto_flow_aop_info."aop_desc" is '描述';
comment on column auto_flow_aop_info."aop_position" is '类型 0前置执行 1后置执行';
comment on column auto_flow_aop_info."aop_status" is '状态 0禁用 1启用';
comment on column auto_flow_aop_info."sort_index" is '排序号';
comment on column auto_flow_aop_info."api_id" is '执行的服务id';
comment on column auto_flow_aop_info."create_by" is '创建人';
comment on column auto_flow_aop_info."create_time" is '创建时间';
comment on table auto_flow_aop_info is '服务aop信息';

create table if not exists auto_flow_aop_rule (
    "uuid" varchar(64) not null,
    "aop_id" varchar(64) not null,
    "aop_type" int2 not null,
    "aop_value" text not null,
    "create_time" timestamp(6) not null,
    primary key ("uuid")
);
comment on column auto_flow_aop_rule."uuid" is '主键';
comment on column auto_flow_aop_rule."aop_id" is 'aop id';
comment on column auto_flow_aop_rule."aop_type" is '类型 0:url正则匹配，1:选定匹配，2:排除匹配';
comment on column auto_flow_aop_rule."aop_value" is '匹配值';
comment on column auto_flow_aop_rule."create_time" is '创建时间';
comment on table auto_flow_aop_rule is '服务aop 关联规则信息';