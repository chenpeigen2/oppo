package com.android.systemui.media.muteawait;

import android.annotation.SuppressLint;
import android.media.AudioDeviceAttributes;
import android.media.AudioManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.oplus.channel.client.data.Action;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaMuteAwaitConnectionCli implements CoreStartable {
    private final AudioManager audioManager;
    private final CommandRegistry commandRegistry;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class MuteAwaitCommand implements Command {
        public /* synthetic */ MediaMuteAwaitConnectionCli this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        @SuppressLint({"MissingPermission"})
        public void execute(PrintWriter printWriter, List<String> list) {
            MediaMuteAwaitConnectionCli mediaMuteAwaitConnectionCli = this.this$0;
            AudioDeviceAttributes audioDeviceAttributes = new AudioDeviceAttributes(2, Integer.parseInt(list.get(0)), EarphoneController.COLUMN_ADDRESS, list.get(1), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
            String str = list.get(2);
            if (Intrinsics.areEqual(str, Action.LIFE_CIRCLE_VALUE_START)) {
                mediaMuteAwaitConnectionCli.audioManager.muteAwaitConnection(new int[]{1}, audioDeviceAttributes, 5L, MediaMuteAwaitConnectionCliKt.TIMEOUT_UNITS);
            } else if (Intrinsics.areEqual(str, "cancel")) {
                mediaMuteAwaitConnectionCli.audioManager.cancelMuteAwaitConnection(audioDeviceAttributes);
            } else {
                ActionReceiver$$ExternalSyntheticOutline1.m("Must specify `start` or `cancel`; was ", str, printWriter);
            }
        }

        @Override // com.android.systemui.statusbar.commandline.Command
        public void help(PrintWriter printWriter) {
            printWriter.println("Usage: adb shell cmd statusbar media-mute-await [type] [name] [start|cancel]");
        }
    }

    public MediaMuteAwaitConnectionCli(CommandRegistry commandRegistry, AudioManager audioManager) {
        this.commandRegistry = commandRegistry;
        this.audioManager = audioManager;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CommandRegistry commandRegistry = this.commandRegistry;
        MediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0 mediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0 = new MediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0();
        mediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        commandRegistry.registerCommand("media-mute-await", mediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0);
    }
}
