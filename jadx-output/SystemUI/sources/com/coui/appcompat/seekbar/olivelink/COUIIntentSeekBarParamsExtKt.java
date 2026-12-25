package com.coui.appcompat.seekbar.olivelink;

import com.coui.appcompat.seekbar.olivelink.COUIIntentSeekBarParams;
import com.coui.iola.SpringData;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIIntentSeekBarParamsExtKt {
    private static final COUIIntentSeekBarParams cOUIIntentSeekBarParamsDefault = new COUIIntentSeekBarParams(new SpringData(0.0f, 0.7f, 0.0f), new SpringData(0.0f, 0.7f, 0.0f));

    public static final COUIIntentSeekBarParams get(COUIIntentSeekBarParams.Companion companion) {
        return cOUIIntentSeekBarParamsDefault;
    }

    public static final void observe(COUIIntentSeekBarParams cOUIIntentSeekBarParams, Object obj, Function1 function1) {
    }

    public static final COUIIntentSeekBarParams get(COUIIntentSeekBarParams.Companion companion, String str, String str2) {
        return cOUIIntentSeekBarParamsDefault;
    }
}
