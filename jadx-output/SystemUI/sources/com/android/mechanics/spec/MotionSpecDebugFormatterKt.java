package com.android.mechanics.spec;

import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Guarantee;
import com.android.mechanics.spring.SpringParameters;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MotionSpecDebugFormatterKt {
    public static final void appendBreakpointKey(StringBuilder sb, BreakpointKey breakpointKey) {
        if (breakpointKey.getDebugLabel() != null) {
            sb.append(breakpointKey.getDebugLabel());
            sb.append("|");
        }
        sb.append("id:0x");
        int iHashCode = breakpointKey.getIdentity().hashCode();
        CharsKt__CharJVMKt.checkRadix(16);
        sb.append(StringsKt__StringsKt.padStart(Integer.toString(iHashCode, 16), 8, '0'));
    }

    public static void appendBreakpointLine$default(StringBuilder sb, Breakpoint breakpoint) {
        appendIndent(0, sb);
        sb.append("@");
        sb.append(breakpoint.getPosition());
        sb.append(" [");
        appendBreakpointKey(sb, breakpoint.getKey());
        sb.append("]");
        if (!Intrinsics.areEqual(breakpoint.getGuarantee(), Guarantee.None.INSTANCE)) {
            sb.append(" guarantee=");
            sb.append(breakpoint.getKey().getDebugLabel());
        }
        long jM5210getSpringXm82nJY = breakpoint.m5210getSpringXm82nJY();
        if (SpringParameters.m5281getStiffnessimpl(jM5210getSpringXm82nJY) < 100000.0f || SpringParameters.m5280getDampingRatioimpl(jM5210getSpringXm82nJY) != 1.0f) {
            sb.append(" spring=");
            sb.append(SpringParameters.m5281getStiffnessimpl(breakpoint.m5210getSpringXm82nJY()));
            sb.append("/");
            sb.append(SpringParameters.m5280getDampingRatioimpl(breakpoint.m5210getSpringXm82nJY()));
        }
        sb.append(" [");
        sb.append("breakpointHaptics=");
        sb.append(breakpoint.getBreakpointHaptics().toString());
        sb.append("]");
        sb.append('\n');
    }

    public static final void appendIndent(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
    }

    public static final String toDebugString(DirectionalMotionSpec directionalMotionSpec) {
        StringBuilder sb = new StringBuilder();
        appendBreakpointLine$default(sb, (Breakpoint) CollectionsKt___CollectionsKt.first((List) directionalMotionSpec.getBreakpoints()));
        int size = directionalMotionSpec.getMappings().size();
        int i = 0;
        while (i < size) {
            Mapping mapping = directionalMotionSpec.getMappings().get(i);
            appendIndent(2, sb);
            sb.append(mapping.toString());
            sb.append('\n');
            SegmentHaptics segmentHaptics = directionalMotionSpec.getHaptics().get(i);
            appendIndent(2, sb);
            sb.append("segment haptics: " + segmentHaptics);
            sb.append('\n');
            for (SegmentSemanticValues segmentSemanticValues : directionalMotionSpec.getSemantics()) {
                SemanticKey key = segmentSemanticValues.getKey();
                Object obj = segmentSemanticValues.getValues().get(i);
                appendIndent(4, sb);
                sb.append(key.getDebugLabel());
                sb.append("[id:0x");
                int iHashCode = key.getIdentity().hashCode();
                CharsKt__CharJVMKt.checkRadix(16);
                sb.append(StringsKt__StringsKt.padStart(Integer.toString(iHashCode, 16), 8, '0'));
                sb.append("]");
                sb.append("=");
                sb.append(obj);
                sb.append('\n');
            }
            i++;
            appendBreakpointLine$default(sb, directionalMotionSpec.getBreakpoints().get(i));
        }
        return StringsKt__StringsKt.trim(sb.toString()).toString();
    }

    public static final String toDebugString(MotionSpec motionSpec) {
        StringBuilder sb = new StringBuilder();
        if (Intrinsics.areEqual(motionSpec.getMinDirection(), motionSpec.getMaxDirection())) {
            sb.append("unidirectional:\n");
            sb.append(StringsKt__IndentKt.prependIndent(toDebugString(motionSpec.getMinDirection()), "  "));
            sb.append('\n');
        } else {
            sb.append("maxDirection:\n");
            sb.append(StringsKt__IndentKt.prependIndent(toDebugString(motionSpec.getMaxDirection()), "  "));
            sb.append("\nminDirection:\n");
            sb.append(StringsKt__IndentKt.prependIndent(toDebugString(motionSpec.getMinDirection()), "  "));
            sb.append('\n');
        }
        if (!motionSpec.getSegmentHandlers().isEmpty()) {
            sb.append("segmentHandlers:\n");
            for (SegmentKey segmentKey : motionSpec.getSegmentHandlers().keySet()) {
                appendIndent(2, sb);
                appendBreakpointKey(sb, segmentKey.getMinBreakpoint());
                sb.append(segmentKey.getDirection() == InputDirection.Min ? " << " : " >> ");
                appendBreakpointKey(sb, segmentKey.getMaxBreakpoint());
                sb.append('\n');
            }
        }
        return StringsKt__StringsKt.trim(sb.toString()).toString();
    }
}
