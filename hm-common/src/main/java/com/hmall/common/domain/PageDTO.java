package com.hmall.common.domain;

import com.hmall.common.utils.BeanUtils;
import com.hmall.common.utils.CollUtils;
import com.hmall.common.utils.Convert;
import com.github.pagehelper.PageInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageDTO<T> {
    protected Long total;
    protected Long pages;
    protected List<T> list;

    public static <T> PageDTO<T> empty(Long total, Long pages) {
        return new PageDTO<>(total, pages, CollUtils.emptyList());
    }
    public static <T> PageDTO<T> empty(PageInfo<?> page) {
        return new PageDTO<>(page.getTotal(), (long) page.getPages(), CollUtils.emptyList());
    }

    public static <T> PageDTO<T> of(PageInfo<T> page) {
        if(page == null){
            return new PageDTO<>();
        }
        if (CollUtils.isEmpty(page.getList())) {
            return empty(page);
        }
        return new PageDTO<>(page.getTotal(), (long) page.getPages(), page.getList());
    }
    public static <T,R> PageDTO<T> of(PageInfo<R> page, Function<R, T> mapper) {
        if(page == null){
            return new PageDTO<>();
        }
        if (CollUtils.isEmpty(page.getList())) {
            return empty(page);
        }
        return new PageDTO<>(page.getTotal(), (long) page.getPages(),
                page.getList().stream().map(mapper).collect(Collectors.toList()));
    }
    public static <T> PageDTO<T> of(PageInfo<?> page, List<T> list) {
        return new PageDTO<>(page.getTotal(), (long) page.getPages(), list);
    }

    public static <T, R> PageDTO<T> of(PageInfo<R> page, Class<T> clazz) {
        return new PageDTO<>(page.getTotal(), (long) page.getPages(), BeanUtils.copyList(page.getList(), clazz));
    }

    public static <T, R> PageDTO<T> of(PageInfo<R> page, Class<T> clazz, Convert<R, T> convert) {
        return new PageDTO<>(page.getTotal(), (long) page.getPages(), BeanUtils.copyList(page.getList(), clazz, convert));
    }
}
