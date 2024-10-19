# 脚本内容
docker run -it --rm   \
-v /data/certbot/www:/data/letsencrypt  \    
-v /data/certbot/ssl:/etc/letsencrypt  \  
-v /data/certbot/logs:/var/log/letsencrypt \  
certbot/certbot renew

-v /nginx/docker/certbot/www:/data/letsencrypt  \     #与nginx容器共用，http验证目录
-v /nginx/docker/certbot/ssl:/etc/letsencrypt  \     #与nginx容器共用，证书生成目录
-v /nginx/docker/certbot/logs:/var/log/letsencrypt \  #certbot日志

docker restart nginx80

# 定时任务
crontab -e
// 写入内容
0 2 * * * sh /data/certbot >> /data/certbot/logs/certbot-renew.log