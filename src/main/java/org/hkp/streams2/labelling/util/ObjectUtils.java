package org.hkp.streams2.labelling.util;


import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

public class ObjectUtils {

    public static <A, B> B copy(A source, Class<B> clazz) {

        B target = null;
        try {
            target = clazz.getDeclaredConstructor(null).newInstance();
            BeanUtils.copyProperties(source, target);
        } catch (Exception ignored) {

        }

        return target;
    }

    public static <A, B> B copy(A source, B target) {
        BeanUtils.copyProperties(source, target);
        return target;
    }

    public static <A, B> List<B> copyList(List<A> sources, Class<B> clazz) {

        List<B> targets = new ArrayList<>();

        sources.forEach(source -> {
            B target = null;
            try {
                target = clazz.getDeclaredConstructor(null).newInstance();
                BeanUtils.copyProperties(source, target);
            } catch (Exception ignored) {

            }
            targets.add(target);
        });

        return targets;
    }
}
