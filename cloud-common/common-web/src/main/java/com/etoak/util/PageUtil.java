package com.etoak.util;

import com.etoak.common.core.vo.PageVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

public class PageUtil {

    public static final String PAGE_NUM = "pageNum";
    public static final String PAGE_SIZE = "pageSize";

    // 设置分页条件
    public static void startPage() {
        String pageNumStr = ServletUtil.getRequest().getParameter(PAGE_NUM);
        String pageSizeStr = ServletUtil.getRequest().getParameter(PAGE_SIZE);

        int pageNum = StringUtils.isEmpty(pageNumStr) ? 1 : Integer.parseInt(pageNumStr);
        int pageSize = StringUtils.isEmpty(pageSizeStr) ? 10 : Integer.parseInt(pageSizeStr);
        PageHelper.startPage(pageNum, pageSize);
    }

    /**
     * 封装分页结果
     */
    public static <T> PageVO<T> getPageVO(List<T> rows) {
        PageInfo<T> pageInfo = new PageInfo<>(rows);
        return new PageVO<>(pageInfo.getTotal(),rows);
    }
}
