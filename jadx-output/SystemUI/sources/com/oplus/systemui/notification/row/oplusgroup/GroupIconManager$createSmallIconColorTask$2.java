package com.oplus.systemui.notification.row.oplusgroup;

import android.app.Notification;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.notification.row.oplusgroup.GroupIconManager;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class GroupIconManager$createSmallIconColorTask$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ NotificationEntry $entry;
    final /* synthetic */ Drawable $existingIcon;
    final /* synthetic */ String $key;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    final /* synthetic */ GroupIconManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.oplusgroup.GroupIconManager$createSmallIconColorTask$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ GroupIconManager.IconInfo $iconInfo;
        final /* synthetic */ String $key;
        int label;
        final /* synthetic */ GroupIconManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GroupIconManager groupIconManager, String str, GroupIconManager.IconInfo iconInfo, Continuation continuation) {
            super(2, continuation);
            this.this$0 = groupIconManager;
            this.$key = str;
            this.$iconInfo = iconInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$key, this.$iconInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.iconInfoMap.put(this.$key, this.$iconInfo);
            GroupIconManager.IconInfo iconInfo = this.$iconInfo;
            String str = this.$key;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                String hexString = Integer.toHexString(iconInfo.getLightColor());
                String hexString2 = Integer.toHexString(iconInfo.getDarkColor());
                String hexString3 = Integer.toHexString(iconInfo.getSeedColor());
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("createSmallIconColorTask: lightColor=", hexString, " darkColor=", hexString2, " seedColor=");
                sbM.append(hexString3);
                sbM.append(" key=");
                sbM.append(str);
                Log.d("SystemUi--Notification", "GroupIconManager-->".concat(sbM.toString()));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupIconManager$createSmallIconColorTask$2(Drawable drawable, NotificationEntry notificationEntry, GroupIconManager groupIconManager, String str, Continuation continuation) {
        super(2, continuation);
        this.$existingIcon = drawable;
        this.$entry = notificationEntry;
        this.this$0 = groupIconManager;
        this.$key = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GroupIconManager$createSmallIconColorTask$2(this.$existingIcon, this.$entry, this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupIconManager$createSmallIconColorTask$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawableLoadDrawable;
        Icon smallIcon;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            GroupIconManager.IconInfo iconInfo = (GroupIconManager.IconInfo) this.L$2;
            ResultKt.throwOnFailure(obj);
            return iconInfo;
        }
        ResultKt.throwOnFailure(obj);
        Drawable drawable = this.$existingIcon;
        if (drawable == null || (constantState = drawable.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableLoadDrawable = drawableNewDrawable.mutate()) == null) {
            Notification notification = this.$entry.getSbn().getNotification();
            drawableLoadDrawable = (notification == null || (smallIcon = notification.getSmallIcon()) == null) ? null : smallIcon.loadDrawable(this.this$0.context);
            if (drawableLoadDrawable == null) {
                return null;
            }
        }
        boolean zIsGrayscaleIcon = this.this$0.oplusContrastColorUtil.isGrayscaleIcon(drawableLoadDrawable);
        Triple<Integer, Integer, Integer> expandedPillBgColor = GroupIconManager.Companion.getExpandedPillBgColor(this.this$0.context, drawableLoadDrawable);
        GroupIconManager.IconInfo iconInfo2 = new GroupIconManager.IconInfo(expandedPillBgColor.getFirst().intValue(), expandedPillBgColor.getSecond().intValue(), expandedPillBgColor.getThird().intValue(), Boxing.boxBoolean(zIsGrayscaleIcon));
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$key, iconInfo2, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(drawableLoadDrawable);
        this.L$1 = SpillingKt.nullOutSpilledVariable(expandedPillBgColor);
        this.L$2 = iconInfo2;
        this.Z$0 = zIsGrayscaleIcon;
        this.label = 1;
        return BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended ? coroutine_suspended : iconInfo2;
    }
}
