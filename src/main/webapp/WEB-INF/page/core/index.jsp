<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta charset="UTF-8">
    <title>前置机程序控制</title>
    <script src="${path}/static/js/common/jquery-3.5.1.min.js"></script>
    <script src="${path}/static/js/common/tools2.0.js"></script>
    <style>
        .mydiv{
            height: 50px;

        }
        span{
            font-size: 20px
        }
        input{
            width: 16px;
            height: 16px;
        }
        .redisbt{
            line-height:35px;
            height:35px;
            width:170px;
            color:#ffffff;
            background-color:#4a8cf7;
            font-size:16px;
            font-weight:normal;
            font-family:Arial;
            border:0px solid #dcdcdc;
            -webkit-border-top-left-radius:3px;
            -moz-border-radius-topleft:3px;
            border-top-left-radius:3px;
            -webkit-border-top-right-radius:3px;
            -moz-border-radius-topright:3px;
            border-top-right-radius:3px;
            -webkit-border-bottom-left-radius:3px;
            -moz-border-radius-bottomleft:3px;
            border-bottom-left-radius:3px;
            -webkit-border-bottom-right-radius:3px;
            -moz-border-radius-bottomright:3px;
            border-bottom-right-radius:3px;
            -moz-box-shadow: inset 0px 0px 0px 0px #ffffff;
            -webkit-box-shadow: inset 0px 0px 0px 0px #ffffff;
            box-shadow: inset 0px 0px 0px 0px #ffffff;
            text-align:center;
            display:inline-block;
            text-decoration:none;
        }
        .redisbt:hover{
            background-color:#4a8cf7;
        }
        table {
            border-right: 1px solid #000000;
            border-bottom: 1px solid #000000;
            text-align: center;
        }

        table th {
            border-left: 1px solid #000000;
            border-top: 1px solid #000000;
        }

        table td {
            border-left: 1px solid #000000;
            border-top: 1px solid #000000;
        }
    </style>
</head>
<body onload="doInit()">
    <div style="text-align:center">
        <div class="mydiv">
            <a href='#' class='redisbt' onclick="clearRedis()">清除Redis缓存</a>
        </div>
        <div class="mydiv" style="padding-top: 20px;">
            <span style="background-color: aliceblue;">当前<span style="color: dodgerblue">“定时任务”</span>状态：</span>
            <label><input type="radio" name="task" value="1"/><span>开</span></label>
            <label><input type="radio" name="task" value="0"/><span>关</span></label>
            <%--<button style="font-size: 17px;margin-left: 20px;color: black;background: aliceblue;"
                    onclick="restartTask()">定时任务重启</button>--%>
        </div>
        <div class="mydiv" style="padding-top: 20px;text-align:center;">
            <table id="tableCount" style="width: 60%;margin:auto;">
                <tr>
                    <th>类型</th>
                    <th>数量</th>
                </tr>
            </table>
        </div>
    </div>


<script type="text/javascript">
    //页面初始化
    function doInit(){
        taskState();
        tableCountinint();
        $("input[name='task']").change(function(){
            var state = $("input[name='task']:checked").val();
            var jsonRs = tools.requestJsonRs("/schedulingSystem/setTaskState",{"state":state});
            if(jsonRs.code == 200){
                alert(jsonRs.message);
            }
        });
    }

    //redis数据量
    function tableCountinint(){
        var jsonRs = tools.requestJsonRs("/schedulingSystem/getRedisData");
        if(jsonRs.code == 200){
            var data = jsonRs.data;
            var html = "<tr><td>勤务mq（queue）</td><td>"+data.mq_qw+"</td></tr>";
            html+="<tr><td>公共mq（topic）</td><td>"+data.mq_public+"</td></tr>";
            html+="<tr><td>省际客运mq（queue）</td><td>"+data.mq_sjkywf+"</td></tr>";
            html+="<tr><td>网约车GPSHBASE</td><td>"+data.redis_wyc+"</td></tr>";
            html+="<tr><td>网约车运单HBASE</td><td>"+data.redis_wycdd+"</td></tr>";
            html+="<tr><td>旅游GPS_HBASE</td><td>"+data.redis_ly+"</td></tr>";
            html+="<tr><td>省际GPS_HBASE</td><td>"+data.redis_sj+"</td></tr>";
            html+="<tr><td>危险GPS_HBASE</td><td>"+data.redis_wx+"</td></tr>";
            html+="<tr><td>两客一危GPS_HBASE</td><td>"+data.redis_lkyw+"</td></tr>";
            $("#tableCount").append(html);
            console.log(data)
        }






    }

    //获取定时任务状态
    function taskState() {
        var GET_TASK_STATE = "/schedulingSystem/getTaskState";
        var jsonRs = tools.requestJsonRs(GET_TASK_STATE);
        if(jsonRs.code == 200){
            $(":radio[name='task'][value='" + jsonRs.data + "']").prop("checked", "checked");
        }
    }


    /**
     * 清空Redis
     */
    function clearRedis() {
        var jsonRs = tools.requestJsonRs("/schedulingSystem/allRemoveRedis",{"redisState":false});
        if(jsonRs.code == 200){
            alert(jsonRs.message);
        }
    }

    /**
     * 重启定时任务
     */
    function restartTask(){
        var jsonRs = tools.requestJsonRs("/schedulingSystem/restartTask");
        if(jsonRs.code == 200){
            alert(jsonRs.message);
        }
    }

</script>
</body>
</html>