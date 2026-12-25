package com.android.systemui.decor;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.ScreenDecorations$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.commandline.OptionalSubCommand;
import com.android.systemui.statusbar.commandline.ParseableCommand;
import com.android.systemui.statusbar.commandline.SingleArgParamOptional;
import com.android.systemui.statusbar.commandline.Type;
import com.android.systemui.statusbar.commandline.ValueParser;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenDecorCommand extends ParseableCommand {
    public static final /* synthetic */ KProperty[] $$delegatedProperties = {new PropertyReference1Impl(ScreenDecorCommand.class, "debug", "getDebug()Ljava/lang/Boolean;", 0), ExpandHelper$$ExternalSyntheticOutline0.m(Reflection.factory, ScreenDecorCommand.class, LauncherMessenger.KEY_COLOR, "getColor()Ljava/lang/Integer;", 0), new PropertyReference1Impl(ScreenDecorCommand.class, "roundedTop", "getRoundedTop()Lcom/android/systemui/decor/RoundedCornerSubCommand;", 0), new PropertyReference1Impl(ScreenDecorCommand.class, "roundedBottom", "getRoundedBottom()Lcom/android/systemui/decor/RoundedCornerSubCommand;", 0), new PropertyReference1Impl(ScreenDecorCommand.class, "faceAuthScreen", "getFaceAuthScreen()Ljava/lang/Integer;", 0)};
    public static final Companion Companion = new Companion();
    public static final String SCREEN_DECOR_CMD_NAME = "screen-decor";
    private final Callback callback;
    private final SingleArgParamOptional color$delegate;
    private final SingleArgParamOptional debug$delegate;
    private final SingleArgParamOptional faceAuthScreen$delegate;
    private final OptionalSubCommand roundedBottom$delegate;
    private final OptionalSubCommand roundedTop$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
        void onExecute(ScreenDecorCommand screenDecorCommand, PrintWriter printWriter);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenDecorCommand(Callback callback) {
        super(SCREEN_DECOR_CMD_NAME, null);
        this.callback = callback;
        Type type = Type.INSTANCE;
        this.debug$delegate = param("debug", null, "Enter or exits debug mode. Effectively makes the corners visible and allows for overriding the path data for the anti-aliasing corner paths and display cutout.", type.getBoolean());
        ValueParser string = type.getString();
        ScreenDecorCommand$special$$inlined$map$1 screenDecorCommand$special$$inlined$map$1 = new ScreenDecorCommand$special$$inlined$map$1();
        screenDecorCommand$special$$inlined$map$1.$this_map = string;
        VarHandle.storeStoreFence();
        this.color$delegate = param(LauncherMessenger.KEY_COLOR, "c", "Set a specific color for the debug assets. See Color#parseString() for accepted inputs.", screenDecorCommand$special$$inlined$map$1);
        this.roundedTop$delegate = subCommand(new RoundedCornerSubCommand("rounded-top"));
        this.roundedBottom$delegate = subCommand(new RoundedCornerSubCommand("rounded-bottom"));
        this.faceAuthScreen$delegate = param("faceAuthScreen", null, "Specify a screen to show face auth animation. 0:outer(default screen), 1:inner", type.getInt());
    }

    @Override // com.android.systemui.statusbar.commandline.ParseableCommand
    public void execute(PrintWriter printWriter) {
        ((ScreenDecorations$$ExternalSyntheticLambda3) this.callback).onExecute(this, printWriter);
    }

    public final Integer getColor() {
        return (Integer) this.color$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final Boolean getDebug() {
        return (Boolean) this.debug$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final Integer getFaceAuthScreen() {
        return (Integer) this.faceAuthScreen$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final RoundedCornerSubCommand getRoundedBottom() {
        return (RoundedCornerSubCommand) this.roundedBottom$delegate.getValue((Object) this, $$delegatedProperties[3]);
    }

    public final RoundedCornerSubCommand getRoundedTop() {
        return (RoundedCornerSubCommand) this.roundedTop$delegate.getValue((Object) this, $$delegatedProperties[2]);
    }

    public String toString() {
        return "ScreenDecorCommand(debug=" + getDebug() + ", color=" + getColor() + ", faceAuthScreen=" + getFaceAuthScreen() + ", roundedTop=" + getRoundedTop() + ", roundedBottom=" + getRoundedBottom() + ")";
    }
}
