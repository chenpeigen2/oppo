package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ChannelEditorDialogController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ChannelEditorDialogController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationChannelGroup notificationChannelGroup = (NotificationChannelGroup) obj;
                Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(notificationChannelGroup.getChannels());
                ChannelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1 channelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1 = new ChannelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1();
                channelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1.$group$inlined = notificationChannelGroup;
                VarHandle.storeStoreFence();
                return SequencesKt___SequencesKt.filterNot(SequencesKt___SequencesKt.sortedWith(sequenceAsSequence, channelEditorDialogController$getDisplayableChannels$lambda$4$$inlined$compareBy$1), new ChannelEditorDialogController$$ExternalSyntheticLambda1(1));
            default:
                return Boolean.valueOf(((NotificationChannel) obj).isImportanceLockedByCriticalDeviceFunction());
        }
    }
}
