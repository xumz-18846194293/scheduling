package com.bdsoft.perdept.model;

import java.util.List;

public class ResponsePeople {
    // 返回条数
    private Long total;
    // 返回执法人员实体
    private List<PeopleInfo> items;

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<PeopleInfo> getItems() {
        return items;
    }

    public void setItems(List<PeopleInfo> items) {
        this.items = items;
    }
}
