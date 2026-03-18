package com.linda.entity;

import java.util.List;

/**
 * @author: Linda
 * @date: 2026/3/15 13:44
 * @description:
 */
public class PageBean<T> {
    private int currentPage;      // 当前页码
    private int pageSize;         // 每页显示数量
    private int totalCount;       // 总记录数
    private int totalPage;        // 总页数
    private List<T> data;         // 当前页数据

    // Getters and Setters
    public int getCurrentPage() { return currentPage; }
    public void setCurrentPage(int currentPage) { this.currentPage = currentPage; }

    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }

    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }

    public int getTotalPage() {
        return (int) Math.ceil((double) totalCount / pageSize);
    }

    public List<T> getData() { return data; }
    public void setData(List<T> data) { this.data = data; }
}

