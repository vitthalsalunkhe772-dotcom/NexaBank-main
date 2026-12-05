# Jenkins — CI/CD Setup

## Start Jenkins on your server
```bash
# SSH into your server first
cd ~/banking-backend/jenkins
docker-compose -f docker-compose.jenkins.yml up -d
```

## Access Jenkins
Open: http://YOUR_SERVER_IP:8080

## Get initial admin password
```bash
docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword
```

## Setup steps
1. Open Jenkins in browser
2. Enter the initial admin password
3. Install suggested plugins
4. Create admin user
5. Create new Pipeline job:
   - New Item → Pipeline
   - Pipeline script from SCM
   - SCM: Git
   - Repository URL: your GitHub repo
   - Script path: Jenkinsfile
6. Save and click Build Now

## Auto-trigger on git push
1. In Jenkins job → Configure → Build Triggers
2. Check: GitHub hook trigger for GITScm polling
3. In GitHub repo → Settings → Webhooks
4. Add webhook: http://YOUR_SERVER_IP:8080/github-webhook/

Now every git push triggers a full build and deploy automatically!
