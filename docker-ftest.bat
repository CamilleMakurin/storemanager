
echo Cleaning...
call gradlew.bat server:clean
echo Cleaning done
echo Building UI...
call gradlew.bat server:buildui
echo Finished building UI
echo Building application...
call gradlew.bat server:build
echo Finished building application
echo Starting docker containers...
cd docker
docker-compose  -f docker-compose.ftest.yml up -d


