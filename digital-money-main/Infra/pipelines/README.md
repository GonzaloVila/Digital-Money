# Remote Trigger Jenkins Pipeline

## Remote without SSL

1. Manage Jenkins
2. go to /user/username/configure
3. Add new token : copy
4. set requets like curl -X POST http://username:tokenJenkins@3.90.249.252:8080/job/digital-money-backend-clean/build?token=benjhaski-tolot -H "Jenkins-Crump:tokenJenkins"
