#set( $symbol_pound = '#' )
#set( $symbol_dollar = '$' )
#set( $symbol_escape = '\' )
${symbol_pound}!/bin/sh

JAVA_PATH=/usr/local/sbin/java
HERE_PATH=/svc/app/
SERVICE_NAME=${artifactId}
PID_FILE=${symbol_dollar}{HERE_PATH}/pid/${symbol_dollar}{SERVICE_NAME}.pid
JAR_NAME=${symbol_dollar}{SERVICE_NAME}.jar

${symbol_pound}${symbol_pound} GC config
GC_LOG_PATH=/logs/gcLog/${symbol_dollar}{SERVICE_NAME}/gc.log
JAVA_OPTION="${symbol_dollar}{JAVA_OPTION} -Xms512M -Xmx512M -XX:MaxMetaspaceSize=256m" 
JAVA_OPTION="${symbol_dollar}{JAVA_OPTION} -XX:+UseConcMarkSweepGC" 
JAVA_OPTION="${symbol_dollar}{JAVA_OPTION} -verbose:gc -XX:+PrintGCTimeStamps -XX:+PrintHeapAtGC -XX:+PrintGCDetails" 
JAVA_OPTION="${symbol_dollar}{JAVA_OPTION} -Xloggc:${symbol_dollar}{GC_LOG_PATH}" 
JAVA_OPTION="${symbol_dollar}{JAVA_OPTION} -XX:+UseGCLogFileRotation -XX:NumberOfGCLogFiles=9 -XX:GCLogFileSize=20m" 

${symbol_pound}${symbol_pound} Spring config
SPRING_OPTION="${symbol_dollar}{SPRING_OPTION} -Dspring.config.location=../config/ -Dspring.profiles.active=dev"

case ${symbol_dollar}1 in
start)
  echo ""
  PCOUNT=`ps -ef |grep ${symbol_dollar}{SERVICE_NAME} |grep -v grep |wc -l`
  if [ ${symbol_dollar}PCOUNT -ne 0 ]
  then
    echo "already run ${symbol_dollar}{SERVICE_NAME} . pid:`cat ${symbol_dollar}PID_FILE`"
  else
    ${symbol_dollar}{JAVA_PATH} -classpath .:../config ${symbol_dollar}{SPRING_OPTION} ${symbol_dollar}{JAVA_OPTION}  -DAppName=${symbol_dollar}{SERVICE_NAME} -jar ${symbol_dollar}{JAR_NAME} 1>&2 &

    echo "${symbol_dollar}!" > ${symbol_dollar}{PID_FILE}
    echo "START ${symbol_dollar}{SERVICE_NAME}. pid:${symbol_dollar}!"
    ps -ef |grep `cat ${symbol_dollar}{PID_FILE}` |grep -v grep
  fi
  echo ""
  ;;
stop)
  echo ""
  kill -9 `cat ${symbol_dollar}{PID_FILE}`
  echo "STOP ${symbol_dollar}{SERVICE_NAME}. pid:`cat ${symbol_dollar}{PID_FILE}`"
  echo ""
  ;;
status)
  echo ""
  echo "STATUS ${symbol_dollar}{SERVICE_NAME}."
  ps -ef |grep ${symbol_dollar}{SERVICE_NAME} |grep -v grep |grep `cat ${symbol_dollar}{PID_FILE}`
  echo ""
  ;;
*)
  echo "./run.sh start|stop|status"
esac
