package com.android.systemui;

import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.statusbar.commandline.Type;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BottomMarginCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(BottomMarginCommand.class, "rotationDegrees", "getRotationDegrees()Ljava/lang/Integer;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, BottomMarginCommand.class, "marginBottomDp", "getMarginBottomDp()Ljava/lang/Float;", 0)};
    public static final Companion Companion = new Companion();
    public static final String NAME = "bottom-margin";
    private static final Set<Integer> ROTATION_DEGREES_OPTIONS;
    private static final Map<Integer, Integer> ROTATION_DEGREES_TO_VALUE_MAPPING;
    private final SingleArgParamOptional marginBottomDp$delegate;
    private final SingleArgParamOptional rotationDegrees$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<Integer> getROTATION_DEGREES_OPTIONS() {
            return BottomMarginCommand.ROTATION_DEGREES_OPTIONS;
        }
    }

    static {
        Map<Integer, Integer> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(0, 0), TuplesKt.to(90, 1), TuplesKt.to(180, 2), TuplesKt.to(270, 3));
        ROTATION_DEGREES_TO_VALUE_MAPPING = mapMapOf;
        ROTATION_DEGREES_OPTIONS = mapMapOf.keySet();
    }

    public BottomMarginCommand() {
        super(NAME, null);
        Type type = Type.INSTANCE;
        this.rotationDegrees$delegate = param("rotation", "r", "For which rotation the margin should be set. One of 0, 90, 180, 270", type.getInt());
        this.marginBottomDp$delegate = param("margin", "m", "Margin amount, in dp. Can be a fractional value, such as 10.5", type.getFloat());
    }

    private final Integer getRotationDegrees() {
        return (Integer) this.rotationDegrees$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ void getRotationValue$annotations() {
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
    }

    public final Float getMarginBottomDp() {
        return (Float) this.marginBottomDp$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Integer getRotationValue() {
        return ROTATION_DEGREES_TO_VALUE_MAPPING.get(getRotationDegrees());
    }
}
