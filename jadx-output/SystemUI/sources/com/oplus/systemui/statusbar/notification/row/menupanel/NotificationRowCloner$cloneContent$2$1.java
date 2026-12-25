package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.RenderNode;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.widget.ImageView;
import androidx.tracing.Trace;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class NotificationRowCloner$cloneContent$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ImageView $contentView;
    final /* synthetic */ ExpandableNotificationRow $originView;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationRowCloner$cloneContent$2$1(ExpandableNotificationRow expandableNotificationRow, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.$originView = expandableNotificationRow;
        this.$contentView = imageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationRowCloner$cloneContent$2$1(this.$originView, this.$contentView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationRowCloner$cloneContent$2$1) create((ExpandableNotificationRow) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OplusNotificationEntryEx ex;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        NotificationEntry entry = this.$originView.getEntry();
        Trace.beginSection("capture view " + ((entry == null || (ex = entry.getEx()) == null) ? null : ex.getEncryptionKey()));
        OplusNotificationEntryEx ex2 = this.$originView.getEntry().getEx();
        RenderNode renderNode = new RenderNode(FileProvider$$ExternalSyntheticOutline0.m("Bitmap CloneContent ", ex2 != null ? ex2.getEncryptionKey() : null));
        renderNode.setPosition(0, 0, this.$originView.getWidth(), this.$originView.getActualHeight());
        NotificationRowCloner.Companion.captureCanvas(renderNode.beginRecording(), this.$originView);
        renderNode.endRecording();
        ExpandableNotificationRow expandableNotificationRow = this.$originView;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapCreateHardwareBitmap = HardwareRenderer.createHardwareBitmap(renderNode, expandableNotificationRow.getWidth(), expandableNotificationRow.getActualHeight());
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "createHardwareBitmap speed ", " ms", "NotificationRowCloner-->"));
        }
        this.$contentView.setImageBitmap(bitmapCreateHardwareBitmap);
        android.os.Trace.endSection();
        return Unit.INSTANCE;
    }
}
