package com.coui.animatekit.core.log;

import android.os.Looper;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.coui.animatekit.core.context.AnimationContext;
import com.coui.animatekit.core.context.IAnimationContext;
import com.coui.animatekit.core.context.IRTSurfaceAnimationContext;
import com.coui.animatekit.curve.IAnimCurve;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AnimationLogFormatterKt {
    private static final String EVENT_PREFIX = "AK_EVENT";

    public static final String buildStructuredEvent(String str, Pair<String, ? extends Object>... pairArr) {
        StringBuilder sb = new StringBuilder("AK_EVENT event=");
        sb.append(str);
        for (Pair<String, ? extends Object> pair : pairArr) {
            String str2 = (String) pair.component1();
            Object objComponent2 = pair.component2();
            if (objComponent2 != null) {
                sb.append(' ');
                sb.append(str2);
                sb.append('=');
                sb.append(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(objComponent2.toString(), ' ', '_', false), '\n', '_', false), '\r', '_', false));
            }
        }
        return sb.toString();
    }

    public static final String cancelReasonName(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "START_FAILED" : "PARENT_ANIMATOR_CANCELED" : "REPLACED_BY_NEW_ANIMATION" : "USER_REQUEST" : "OK";
    }

    public static final String executionLaneForLog(IAnimationContext iAnimationContext) {
        return iAnimationContext == null ? "Sync" : iAnimationContext instanceof IRTSurfaceAnimationContext ? "RT" : iAnimationContext instanceof AnimationContext ? Intrinsics.areEqual(((AnimationContext) iAnimationContext).getLooper(), Looper.getMainLooper()) ? "Main" : "Worker" : "Other";
    }

    public static final String targetLabelOf(Object obj) {
        if (obj == null) {
            return "unknown";
        }
        String simpleName = obj.getClass().getSimpleName();
        if (StringsKt__StringsKt.isBlank(simpleName)) {
            simpleName = "Object";
        }
        String hexString = Integer.toHexString(System.identityHashCode(obj));
        String string = obj.toString();
        if (string.length() > 80) {
            string = string.substring(0, 80);
        }
        return simpleName + "@" + hexString + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + string;
    }

    public static final List<Pair<String, Object>> toCurveFields(IAnimCurve iAnimCurve) {
        if (iAnimCurve instanceof IAnimCurve.Spring) {
            IAnimCurve.Spring spring = (IAnimCurve.Spring) iAnimCurve;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("curveType", "Spring"), TuplesKt.to("response", Float.valueOf(spring.getResponse())), TuplesKt.to("bounce", Float.valueOf(spring.getBounce())), TuplesKt.to("minimumVisibleChange", Float.valueOf(spring.getMinimumVisibleChange())), TuplesKt.to("blendDurationMs", Long.valueOf(spring.getBlendDurationMs()))});
        }
        if (iAnimCurve instanceof IAnimCurve.Timing) {
            IAnimCurve.Timing timing = (IAnimCurve.Timing) iAnimCurve;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("curveType", "Timing"), TuplesKt.to("durationMs", Long.valueOf(timing.getDurationMs())), TuplesKt.to("interpolator", timing.getInterpolator().getClass().getSimpleName())});
        }
        if (iAnimCurve instanceof IAnimCurve.Fling) {
            IAnimCurve.Fling fling = (IAnimCurve.Fling) iAnimCurve;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("curveType", "Fling"), TuplesKt.to("friction", Float.valueOf(fling.getFriction())), TuplesKt.to("minimumVisibleChange", Float.valueOf(fling.getMinimumVisibleChange()))});
        }
        if (iAnimCurve == null) {
            return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("curveType", "unknown"));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
