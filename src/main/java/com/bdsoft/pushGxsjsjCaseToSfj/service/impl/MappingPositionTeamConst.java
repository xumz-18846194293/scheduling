package com.bdsoft.pushGxsjsjCaseToSfj.service.impl;

import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 描述.TODO
 *
 * @author wzk
 * 2025年06月27日 18:53:00
 */
public class MappingPositionTeamConst {

    @Data
    static class PositionTeam {
        private String zdid;
        private String zdmc;
        private String longitude;
        private String latitude;
        public PositionTeam(String zdid, String zdmc, String longitude, String latitude) {
            this.zdid = zdid;
            this.zdmc = zdmc;
            this.longitude = longitude;
            this.latitude = latitude;
        }
    }
    /**
     * ZDID,ZDMC,LONGITUDE,LATITUDE
     * 137       	一支队            	116.445496                                        	39.935205
     * 144       	二支队            	116.306898                                        	39.848354
     * 150       	三支队            	116.431419                                        	39.884022
     * 156       	四支队            	116.392277                                        	39.895201
     * 162       	五支队            	116.488499                                        	39.858171
     * 169       	六支队            	116.287968                                        	39.944822
     * 176       	七支队            	116.291603                                        	39.831106
     * 183       	八支队            	116.217337                                        	39.989090
     * 189       	九支队            	116.241875                                        	40.211444
     * 208       	十支队            	116.668347                                        	40.135977
     * 228       	十一支队         	116.581007                                        	40.071954
     * 235       	十二支队         	116.431735                                        	39.622881
     * 242       	十三支队         	116.381871                                        	39.885535
     * 255       	十四支队         	116.291529                                        	39.831053
     * 260       	十五支队         	116.371653                                        	39.908978
     * 265       	十六支队         	116.356574                                        	39.831419
     * 733       	怀柔区交通局   	116.635281                                        	40.31704
     * 735       	密云区交通局   	116.833129                                        	40.372751
     * 736       	延庆区交通局   	115.989311                                        	40.457913
     * 737       	门头沟区交通局	    116.120154                                        	39.939467
     * 738       	房山区交通局   	116.120177                                        	39.728231
     * 739       	通州区交通委员会   116.646098                                        	39.897892
     * 740       	顺义区交通局   	116.654352                                        	40.157138
     * 741       	昌平区交通局   	116.237669                                        	40.234812
     * 742       	大兴区交通局   	116.344376                                        	39.726775
     */
    public static final List<Map<String, PositionTeam>> POSITION_TEAM_LIST = new ArrayList<>();

    static {
        // 根据注释数据初始化列表
        addPositionTeam("119", "北京市交通运输综合执法总队", "116.359800", "39.944244");
        addPositionTeam("137", "一支队", "116.445496", "39.935205");
        addPositionTeam("144", "二支队", "116.306898", "39.848354");
        addPositionTeam("150", "三支队", "116.431419", "39.884022");
        addPositionTeam("156", "四支队", "116.392277", "39.895201");
        addPositionTeam("162", "五支队", "116.488499", "39.858171");
        addPositionTeam("169", "六支队", "116.287968", "39.944822");
        addPositionTeam("176", "七支队", "116.291603", "39.831106");
        addPositionTeam("183", "八支队", "116.217337", "39.989090");
        addPositionTeam("189", "九支队", "116.241875", "40.211444");
        addPositionTeam("208", "十支队", "116.668347", "40.135977");
        addPositionTeam("228", "十一支队", "116.581007", "40.071954");
        addPositionTeam("235", "十二支队", "116.431735", "39.622881");
        addPositionTeam("242", "十三支队", "116.381871", "39.885535");
        addPositionTeam("255", "十四支队", "116.291529", "39.831053");
        addPositionTeam("260", "十五支队", "116.371653", "39.908978");
        addPositionTeam("265", "十六支队", "116.356574", "39.831419");
        addPositionTeam("733", "怀柔区交通局", "116.635281", "40.31704");
        addPositionTeam("735", "密云区交通局", "116.833129", "40.372751");
        addPositionTeam("736", "延庆区交通局", "115.989311", "40.457913");
        addPositionTeam("737", "门头沟区交通局", "116.120154", "39.939467");
        addPositionTeam("738", "房山区交通局", "116.120177", "39.728231");
        addPositionTeam("739", "通州区交通委员会", "116.646098", "39.897892");
        addPositionTeam("740", "顺义区交通局", "116.654352", "40.157138");
        addPositionTeam("741", "昌平区交通局", "116.237669", "40.234812");
        addPositionTeam("742", "大兴区交通局", "116.344376", "39.726775");
    }

    private static void addPositionTeam(String zdid, String zdmc, String longitude, String latitude) {
        Map<String, PositionTeam> map = new HashMap<>();
        map.put(zdid, new PositionTeam(zdid, zdmc, longitude, latitude));
        POSITION_TEAM_LIST.add(map);
    }
}
