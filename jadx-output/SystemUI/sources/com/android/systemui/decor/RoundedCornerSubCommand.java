package com.android.systemui.decor;

import android.graphics.Path;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParam;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.statusbar.commandline.Type;
import com.android.systemui.statusbar.commandline.ValueParser;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RoundedCornerSubCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(RoundedCornerSubCommand.class, "height", "getHeight()I", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, RoundedCornerSubCommand.class, "width", "getWidth()I", 0), new PropertyReference1Impl(RoundedCornerSubCommand.class, "pathData", "getPathData()Landroid/graphics/Path;", 0), new PropertyReference1Impl(RoundedCornerSubCommand.class, "viewportHeight", "getViewportHeight()Ljava/lang/Float;", 0), new PropertyReference1Impl(RoundedCornerSubCommand.class, "viewportWidth", "getViewportWidth()Ljava/lang/Float;", 0)};
    private final SingleArgParam height$delegate;
    private final SingleArgParam pathData$delegate;
    private final SingleArgParamOptional viewportHeight$delegate;
    private final SingleArgParamOptional viewportWidth$delegate;
    private final SingleArgParam width$delegate;

    public RoundedCornerSubCommand(String str) {
        super(str, null);
        Type type = Type.INSTANCE;
        this.height$delegate = required(param("height", null, "The height of a corner, in pixels.", type.getInt()));
        this.width$delegate = required(param("width", null, "The width of the corner, in pixels. Likely should be equal to the height.", type.getInt()));
        ValueParser string = type.getString();
        RoundedCornerSubCommand$special$$inlined$map$1 roundedCornerSubCommand$special$$inlined$map$1 = new RoundedCornerSubCommand$special$$inlined$map$1();
        roundedCornerSubCommand$special$$inlined$map$1.$this_map = string;
        VarHandle.storeStoreFence();
        this.pathData$delegate = required(param("path-data", HangViewsConstants.JSON_ITEM_INTERVAL, "PathParser-compatible path string to be rendered as the corner drawable. This path should be a closed arc oriented as the top-left corner of the device", roundedCornerSubCommand$special$$inlined$map$1));
        this.viewportHeight$delegate = param("viewport-height", null, "The height of the viewport for the given path string. If null, the corner height will be used.", type.getFloat());
        this.viewportWidth$delegate = param("viewport-width", null, "The width of the viewport for the given path string. If null, the corner width will be used.", type.getFloat());
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
    }

    public final int getHeight() {
        return ((Number) this.height$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final Path getPathData() {
        return (Path) this.pathData$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final float getScaleX() {
        Float viewportWidth = getViewportWidth();
        if (viewportWidth == null) {
            return 1.0f;
        }
        return getWidth() / viewportWidth.floatValue();
    }

    public final float getScaleY() {
        Float viewportHeight = getViewportHeight();
        if (viewportHeight == null) {
            return 1.0f;
        }
        return getHeight() / viewportHeight.floatValue();
    }

    public final Float getViewportHeight() {
        return (Float) this.viewportHeight$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final Float getViewportWidth() {
        return (Float) this.viewportWidth$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final int getWidth() {
        return ((Number) this.width$delegate.getValue(this, $$delegatedProperties[1])).intValue();
    }

    public final DebugRoundedCornerModel toRoundedCornerDebugModel() {
        return new DebugRoundedCornerModel(getPathData(), getWidth(), getHeight(), getScaleX(), getScaleY());
    }

    public String toString() {
        int height = getHeight();
        int width = getWidth();
        Path pathData = getPathData();
        Float viewportHeight = getViewportHeight();
        Float viewportWidth = getViewportWidth();
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("RoundedCornerSubCommand(height=", height, width, ", width=", ", pathData='");
        sbM.append(pathData);
        sbM.append("', viewportHeight=");
        sbM.append(viewportHeight);
        sbM.append(", viewportWidth=");
        sbM.append(viewportWidth);
        sbM.append(")");
        return sbM.toString();
    }
}
