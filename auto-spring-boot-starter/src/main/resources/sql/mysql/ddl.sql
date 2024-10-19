-- api_info definition

CREATE TABLE auto_flow_api_info (
  uuid varchar(64) NOT NULL COMMENT '主键',
  api_name varchar(500) NOT NULL COMMENT '接口名称',
  group_id varchar(64) NOT NULL COMMENT '所属分类id',
  service_type int2 NULL COMMENT '服务类型 0api 1cron',
  api_type int2 NULL COMMENT '类型 0post 1get 2delete 3put',
  api_code varchar(50) NULL COMMENT '编码',
  api_corn varchar(500) NULL COMMENT 'corn周期执行',
  api_corn_next_time timestamp NULL COMMENT '周期执行下次执行时间',
  api_json text NULL COMMENT '设计json数据',
  api_desc text NULL COMMENT '描述',
  api_status int2 NOT NULL COMMENT '状态 0禁用 1启用',
  sort_index int2 NULL COMMENT '排序号',
  create_by varchar(64) NOT NULL COMMENT '创建人',
  create_time timestamp NOT NULL COMMENT '创建时间',
  CONSTRAINT api_info_pkey PRIMARY KEY (uuid)
);


-- api_instance definition

CREATE TABLE auto_flow_api_instance (
  uuid varchar(64) NOT NULL COMMENT '主键',
  api_id varchar(64) NOT NULL COMMENT 'api id',
  api_params_in text NULL COMMENT '入参',
  api_params_out text NULL COMMENT '出参',
  value_json text NOT NULL COMMENT 'json 设计信息',
  log_content text NULL COMMENT '日志内容',
  exe_start_time timestamp NULL COMMENT '开始执行时间',
  exe_end_time timestamp NULL COMMENT '结束执行时间',
  exe_status int2 NOT NULL COMMENT '执行状态 0失败 1成功 2进行中',
  create_time timestamp NOT NULL COMMENT '创建时间',
  CONSTRAINT api_instance_pkey PRIMARY KEY (uuid)
);


-- api_instance_node definition

CREATE TABLE auto_flow_api_instance_node (
   uuid varchar(64) NOT NULL COMMENT '主键',
   api_id varchar(64) NOT NULL COMMENT 'api id',
   api_node_id varchar(64) NOT NULL COMMENT 'api node id',
   api_instance_id varchar(64) NOT NULL COMMENT 'api 实例 id',
   loop_id varchar(64) NULL COMMENT 'api 实例 id',
   node_name varchar(500) NOT NULL COMMENT '节点名称',
   node_tag varchar(100) NULL COMMENT '节点标签',
   process_instance_id varchar(64) NULL COMMENT '子流程实例id',
   log_content text COMMENT '日志内容',
   node_script text NULL COMMENT '节点源码',
   params_in text NULL COMMENT '入参',
   params_out text NULL COMMENT '出参',
   exe_status int2 NOT NULL COMMENT '执行状态 0失败 1成功 2进行中',
   exe_start_time timestamp NULL COMMENT '开始执行时间',
   exe_end_time timestamp NULL COMMENT '结束执行时间',
   create_time timestamp NOT NULL COMMENT '创建时间',
   CONSTRAINT api_instance_node_pkey PRIMARY KEY (uuid)
);

-- api_params definition

CREATE TABLE auto_flow_api_params (
    uuid varchar(64) NOT NULL COMMENT '主键',
    api_id varchar(64) NOT NULL COMMENT 'api id',
    param_code varchar(300) NOT NULL COMMENT '参数编码',
    param_type int2 NOT NULL COMMENT '类型 0输入参数 1输出参数',
    request_position int2 NULL COMMENT '请求参数位置 0path 1query 2body 3header',
    date_type int2 NOT NULL COMMENT '数据类型 0数字 1字符串 2布尔 3时间 4map 5数组',
    need_value int2 NULL COMMENT '是否必填',
    param_desc text NULL COMMENT '描述',
    CONSTRAINT api_params_pkey PRIMARY KEY (uuid)
);


-- group_info definition

CREATE TABLE auto_flow_group_info (
    uuid varchar(64) NOT NULL COMMENT '主键',
    name varchar(200) NOT NULL COMMENT '名称',
    group_type int2 NOT NULL COMMENT '类型 0节点 1api接口 3全局参数',
    sort_index int2 NOT NULL COMMENT '排序号',
    create_by varchar(64) NOT NULL COMMENT '创建人',
    create_time timestamp NOT NULL COMMENT '创建时间',
    CONSTRAINT group_info_pkey PRIMARY KEY (uuid)
);


-- node_info definition

CREATE TABLE auto_flow_node_info (
   uuid varchar(64) NOT NULL COMMENT '主键',
   node_name varchar(500) NOT NULL COMMENT '节点名称',
   node_code varchar(300) NOT NULL COMMENT '节点编码',
   node_ico_id text NOT NULL COMMENT '图标id',
   group_id varchar(64) NOT NULL COMMENT '分组id',
   sort_index int4 NOT NULL COMMENT '排序号',
   language_type int2 NOT NULL COMMENT '语言类型 0js 1java 2python',
   node_script text NULL COMMENT '节点源码',
   node_desc text NULL COMMENT '节点描述',
   create_by varchar(500) NOT NULL COMMENT '创建人',
   create_time timestamp NOT NULL COMMENT '创建时间',
   whether_enable int2 NOT NULL COMMENT '是否启用 1启用 0未启用',
   CONSTRAINT node_info_pkey PRIMARY KEY (uuid)
);


-- node_params definition

CREATE TABLE auto_flow_node_params (
     uuid varchar(64) NOT NULL COMMENT '主键',
     node_id varchar(64) NOT NULL COMMENT '节点 id',
     param_code varchar(300) NOT NULL COMMENT '参数编码',
     param_type int2 NOT NULL COMMENT '类型 0输入参数 1输出参数',
     date_type int2 NOT NULL COMMENT '数据类型',
     need_value int2 NOT NULL COMMENT '是否必填',
     param_desc text NULL COMMENT '节点描述',
     CONSTRAINT node_params_pkey PRIMARY KEY (uuid)
);


-- properties_info definition

CREATE TABLE auto_flow_properties_info (
         uuid varchar(64) NOT NULL COMMENT '主键',
         group_id varchar(64) NOT NULL COMMENT '所属分类id',
         properties_code varchar(300) NOT NULL COMMENT '属性编码',
         properties_type int2 NOT NULL COMMENT '属性类型 0数字 1字符串 2布尔 3时间',
         properties_value varchar(500) NOT NULL COMMENT '属性值',
         properties_desc varchar(200) NULL COMMENT '描述',
         create_time timestamp NOT NULL COMMENT '创建时间',
         CONSTRAINT properties_info_pkey PRIMARY KEY (uuid)
);
