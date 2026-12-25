package com.android.systemui.media.controls.domain.pipeline;

import androidx.media3.session.CommandButton;
import androidx.media3.session.MediaController;
import androidx.media3.session.SessionCommand;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class Media3ActionFactory$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SessionCommand sessionCommand;
        CommandButton commandButton = (CommandButton) obj;
        return Boolean.valueOf(commandButton.isEnabled && (sessionCommand = commandButton.sessionCommand) != null && sessionCommand.commandCode == 0 && this.f$0.getAvailableSessionCommands().commands.contains(sessionCommand));
    }
}
