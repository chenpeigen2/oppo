package com.android.systemui.media.taptotransfer;

import android.app.StatusBarManager;
import android.content.Context;
import android.media.MediaRoute2Info;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.media.taptotransfer.receiver.ChipStateReceiver;
import com.android.systemui.media.taptotransfer.sender.ChipStateSender;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttCommandLineHelper implements CoreStartable {
    private final CommandRegistry commandRegistry;
    private final Context context;
    private final Executor mainExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ReceiverCommand implements Command {
        public /* synthetic */ MediaTttCommandLineHelper this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            if (list.isEmpty()) {
                help(printWriter);
                return;
            }
            String str = list.get(0);
            try {
                int receiverStateIdFromName = ChipStateReceiver.Companion.getReceiverStateIdFromName(str);
                StatusBarManager statusBarManager = (StatusBarManager) this.this$0.context.getSystemService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR);
                MediaRoute2Info.Builder builderAddFeature = new MediaRoute2Info.Builder(list.size() >= 3 ? list.get(2) : PictorialAppInfo.ID, "Test Name").addFeature("feature");
                if (list.size() < 2 || !Intrinsics.areEqual(list.get(1), "useAppIcon=false")) {
                    builderAddFeature.setClientPackageName("com.android.systemui");
                }
                statusBarManager.updateMediaTapToTransferReceiverDisplay(receiverStateIdFromName, builderAddFeature.build(), null, null);
            } catch (IllegalArgumentException unused) {
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command name ", str, printWriter);
            }
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: adb shell cmd statusbar media-ttt-chip-receiver <chipState> useAppIcon=[true|false] <id>");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SenderArgs {
        private final String commandName;
        private final String deviceName;
        private String id;
        public boolean showUndo;
        public boolean useAppIcon;

        public SenderArgs(String str, String str2, String str3, boolean z, boolean z2) {
            this.deviceName = str;
            this.commandName = str2;
            this.id = str3;
            this.useAppIcon = z;
            this.showUndo = z2;
        }

        public final String component1() {
            return this.deviceName;
        }

        public final String component2() {
            return this.commandName;
        }

        public final String component3() {
            return this.id;
        }

        public final SenderArgs copy(String str, String str2, String str3, boolean z, boolean z2) {
            return new SenderArgs(str, str2, str3, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SenderArgs)) {
                return false;
            }
            SenderArgs senderArgs = (SenderArgs) obj;
            return Intrinsics.areEqual(this.deviceName, senderArgs.deviceName) && Intrinsics.areEqual(this.commandName, senderArgs.commandName) && Intrinsics.areEqual(this.id, senderArgs.id) && this.useAppIcon == senderArgs.useAppIcon && this.showUndo == senderArgs.showUndo;
        }

        public final String getCommandName() {
            return this.commandName;
        }

        public final String getDeviceName() {
            return this.deviceName;
        }

        public final String getId() {
            return this.id;
        }

        public final boolean getShowUndo() {
            return this.showUndo;
        }

        public final boolean getUseAppIcon() {
            return this.useAppIcon;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.showUndo) + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.deviceName.hashCode() * 31, 31, this.commandName), 31, this.id), 31, this.useAppIcon);
        }

        public final void setId(String str) {
            this.id = str;
        }

        public final void setShowUndo(boolean z) {
            this.showUndo = z;
        }

        public final void setUseAppIcon(boolean z) {
            this.useAppIcon = z;
        }

        public String toString() {
            String str = this.deviceName;
            String str2 = this.commandName;
            String str3 = this.id;
            boolean z = this.useAppIcon;
            boolean z2 = this.showUndo;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SenderArgs(deviceName=", str, ", commandName=", str2, ", id=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str3, ", useAppIcon=", ", showUndo=", sbM, z);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SenderCommand implements Command {
        public /* synthetic */ MediaTttCommandLineHelper this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public void execute(PrintWriter printWriter, List<String> list) {
            Executor executor;
            MediaTttCommandLineHelper$SenderCommand$execute$1 mediaTttCommandLineHelper$SenderCommand$execute$1;
            MediaTttCommandLineHelper mediaTttCommandLineHelper = this.this$0;
            if (list.size() < 2) {
                help(printWriter);
                return;
            }
            SenderArgs senderArgs = new SenderArgs(list.get(0), list.get(1), PictorialAppInfo.ID, true, true);
            if (list.size() != 2) {
                for (String str : list.subList(2, list.size())) {
                    if (Intrinsics.areEqual(str, "useAppIcon=false")) {
                        senderArgs.setUseAppIcon(false);
                    } else if (Intrinsics.areEqual(str, "showUndo=false")) {
                        senderArgs.setShowUndo(false);
                    } else if (str.substring(0, 3).equals("id=")) {
                        senderArgs.setId(str.substring(3));
                    }
                }
            }
            try {
                int senderStateIdFromName = ChipStateSender.Companion.getSenderStateIdFromName(senderArgs.getCommandName());
                Integer numValueOf = Integer.valueOf(senderStateIdFromName);
                StatusBarManager statusBarManager = (StatusBarManager) mediaTttCommandLineHelper.context.getSystemService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR);
                MediaRoute2Info.Builder builderAddFeature = new MediaRoute2Info.Builder(senderArgs.getId(), senderArgs.getDeviceName()).addFeature("feature");
                if (senderArgs.getUseAppIcon()) {
                    builderAddFeature.setClientPackageName("com.android.systemui");
                }
                if ((senderStateIdFromName == 4 || senderStateIdFromName == 5) && senderArgs.getShowUndo()) {
                    executor = mediaTttCommandLineHelper.mainExecutor;
                    mediaTttCommandLineHelper$SenderCommand$execute$1 = new MediaTttCommandLineHelper$SenderCommand$execute$1();
                    mediaTttCommandLineHelper$SenderCommand$execute$1.$displayState = numValueOf;
                    VarHandle.storeStoreFence();
                } else {
                    executor = null;
                    mediaTttCommandLineHelper$SenderCommand$execute$1 = null;
                }
                statusBarManager.updateMediaTapToTransferSenderDisplay(senderStateIdFromName, builderAddFeature.build(), executor, mediaTttCommandLineHelper$SenderCommand$execute$1);
            } catch (IllegalArgumentException unused) {
                ActionReceiver$$ExternalSyntheticOutline1.m("Invalid command name ", senderArgs.getCommandName(), printWriter);
            }
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: adb shell cmd statusbar media-ttt-chip-sender <deviceName> <chipState> useAppIcon=[true|false] id=<id> showUndo=[true|false]");
            printWriter.println("Note: useAppIcon, id, and showUndo are optional additional commands.");
        }
    }

    public MediaTttCommandLineHelper(CommandRegistry commandRegistry, Context context, Executor executor) {
        this.commandRegistry = commandRegistry;
        this.context = context;
        this.mainExecutor = executor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        MediaTttCommandLineHelper$$ExternalSyntheticLambda0 mediaTttCommandLineHelper$$ExternalSyntheticLambda0 = new MediaTttCommandLineHelper$$ExternalSyntheticLambda0(0);
        mediaTttCommandLineHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("media-ttt-chip-sender", mediaTttCommandLineHelper$$ExternalSyntheticLambda0);
        CommandRegistry commandRegistry2 = this.commandRegistry;
        MediaTttCommandLineHelper$$ExternalSyntheticLambda0 mediaTttCommandLineHelper$$ExternalSyntheticLambda02 = new MediaTttCommandLineHelper$$ExternalSyntheticLambda0(1);
        mediaTttCommandLineHelper$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry2.registerCommand("media-ttt-chip-receiver", mediaTttCommandLineHelper$$ExternalSyntheticLambda02);
    }
}
