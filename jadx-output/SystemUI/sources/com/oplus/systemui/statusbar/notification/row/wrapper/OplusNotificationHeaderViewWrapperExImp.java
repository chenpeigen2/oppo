package com.oplus.systemui.statusbar.notification.row.wrapper;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pools;
import android.view.NotificationHeaderView;
import android.view.NotificationTopLineView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.OplusNotificationDateTimeView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.internal.widget.CachingIconView;
import com.android.internal.widget.MessagingLinearLayout;
import com.android.internal.widget.NotificationExpandButton;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.ImageTransformState;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationConversationTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationMessagingTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx;
import com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationTemplateViewWrapperEx;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerExt;
import com.oplus.systemui.common.receiver.SystemDialogReceiver;
import com.oplus.systemui.notification.NotificationIconBadgePackages;
import com.oplus.systemui.notification.row.oplusgroup.GroupIconTransformState;
import com.oplus.systemui.notification.row.oplusgroup.OplusGroupNotificationRowIconView;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplus.systemui.notification.utlils.OplusNotificationUtil;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManage;
import com.oplus.systemui.statusbar.notification.row.menupanel.notificationtop.NotificationTopListManageImpl;
import com.oplus.systemui.statusbar.util.MCSUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import com.oplusos.systemui.notification.commercialize.CommercialBlackListManager;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusNotificationHeaderViewWrapperExImp extends OplusNotificationViewWrapperExImpl implements OplusNotificationHeaderViewWrapperEx {
    public static final Companion Companion = new Companion();
    private static final String MINIMIZED_SECTION_NAME = "Minimized";
    private static final String TAG = "OplusNotificationHeaderViewWrapperExImp";
    private View boundAltExpandTarget;
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob(null));
    private OplusNotificationDateTimeView dateView;
    public int expandButtonContainerMarginTop;
    public int expandButtonMarginLeft;
    public int expandButtonPaddingTop;
    private View expandTouchDelegateChild;
    private View expandTouchDelegateParent;
    private final Runnable expandTouchDelegateRunnable;
    private TextView headerTextDivider;
    private TextView headerTextSecondary;
    private TextView headerTextSecondaryDivider;
    private MessagingLinearLayout imageMessageContainer;
    private Icon lastIcon;
    private ImageView mLabelIcon;
    private ImageView mPhisihingAlertImage;
    private ImageView mRightIcon;
    private Drawable notificationTopIcon;
    public int rightIconStartMargin;
    private Integer rightIconTopMargin;
    public int rightIconWidth;
    private final View.OnClickListener rowClickListener;
    private TextView timeDivider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getBadge$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusNotificationHeaderViewWrapperExImp.this.getBadge(this);
        }
    }

    public OplusNotificationHeaderViewWrapperExImp() {
        OplusNotificationHeaderViewWrapperExImp$rowClickListener$1 oplusNotificationHeaderViewWrapperExImp$rowClickListener$1 = new OplusNotificationHeaderViewWrapperExImp$rowClickListener$1();
        oplusNotificationHeaderViewWrapperExImp$rowClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.rowClickListener = oplusNotificationHeaderViewWrapperExImp$rowClickListener$1;
        OplusNotificationHeaderViewWrapperExImp$expandTouchDelegateRunnable$1 oplusNotificationHeaderViewWrapperExImp$expandTouchDelegateRunnable$1 = new OplusNotificationHeaderViewWrapperExImp$expandTouchDelegateRunnable$1();
        oplusNotificationHeaderViewWrapperExImp$expandTouchDelegateRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.expandTouchDelegateRunnable = oplusNotificationHeaderViewWrapperExImp$expandTouchDelegateRunnable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, android.graphics.drawable.Drawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$getIconWithBadge(com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp r8, android.graphics.drawable.Drawable r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws android.content.res.Resources.NotFoundException {
        /*
            r8.getClass()
            boolean r0 = r10 instanceof com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getIconWithBadge$1
            if (r0 == 0) goto L16
            r0 = r10
            com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getIconWithBadge$1 r0 = (com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getIconWithBadge$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getIconWithBadge$1 r0 = new com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getIconWithBadge$1
            r0.<init>(r8, r10)
        L1b:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L49
            if (r2 != r4) goto L43
            long r1 = r0.J$0
            java.lang.Object r9 = r0.L$4
            android.content.Context r9 = (android.content.Context) r9
            java.lang.Object r4 = r0.L$3
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r5 = (kotlin.jvm.internal.Ref$ObjectRef) r5
            java.lang.Object r6 = r0.L$1
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r6 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r6
            java.lang.Object r0 = r0.L$0
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L85
        L43:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L49:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r10 = r8.getBase()
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r10 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r10
            if (r10 == 0) goto Lb3
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            long r6 = java.lang.System.currentTimeMillis()
            android.content.Context r2 = r8.getContext()
            r0.L$0 = r9
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$1 = r10
            r0.L$2 = r5
            r0.L$3 = r9
            r0.L$4 = r2
            r10 = 0
            r0.I$0 = r10
            r0.I$1 = r10
            r0.J$0 = r6
            r0.I$2 = r10
            r0.label = r4
            java.lang.Object r10 = r8.getBadge(r0)
            if (r10 != r1) goto L81
            return r1
        L81:
            r0 = r9
            r4 = r0
            r9 = r2
            r1 = r6
        L85:
            android.graphics.drawable.Drawable r10 = (android.graphics.drawable.Drawable) r10
            int r8 = r8.resolveHeaderIconContentSizePx()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.String r6 = "OplusNotificationHeaderViewWrapperExImp"
            android.graphics.drawable.Drawable r8 = com.oplus.systemui.notification.row.wrapper.LayerDrawableWithAppIconKt.createBackgroundWithAppIcon(r9, r4, r10, r6, r8)
            if (r8 == 0) goto L99
            r5.element = r8
        L99:
            long r8 = java.lang.System.currentTimeMillis()
            long r8 = r8 - r1
            java.lang.String r10 = "getIconWithLabel cost "
            java.lang.String r8 = androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0.m(r8, r10)
            r9 = 8
            java.lang.String r10 = "Notification"
            com.oplusos.systemui.common.util.LogUtil.i$default(r10, r6, r8, r3, r9)
            T r8 = r5.element
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            if (r8 != 0) goto Lb2
            return r0
        Lb2:
            return r8
        Lb3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.access$getIconWithBadge(com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp, android.graphics.drawable.Drawable, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$updateRightIconWithAppIconIfNeeded(OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp, Drawable drawable) {
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        String packageName;
        ImageView imageView;
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
        if (notificationHeaderViewWrapper != null) {
            ImageView imageView2 = oplusNotificationHeaderViewWrapperExImp.mRightIcon;
            if ((imageView2 != null ? imageView2.getDrawable() : null) == null || (expandableNotificationRow = notificationHeaderViewWrapper.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null || (packageName = sbn.getPackageName()) == null || !FlavorTwoFeatureOption.INSTANCE.shouldUseOpaquePlateIcon(packageName) || (imageView = oplusNotificationHeaderViewWrapperExImp.mRightIcon) == null) {
                return;
            }
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
                drawableMutate = drawable.mutate();
            }
            imageView.setImageDrawable(drawableMutate);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x002f, code lost:
    
        r5 = kotlin.Result.m10817constructorimpl(kotlin.Unit.INSTANCE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0036, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0037, code lost:
    
        r5 = kotlin.Result.m10817constructorimpl(kotlin.ResultKt.createFailure(r5));
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View findLastMessageTextViewById(android.view.ViewGroup r5) {
        /*
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            int r1 = r5.getChildCount()     // Catch: java.lang.Throwable -> L28
            int r1 = r1 + (-1)
        La:
            r2 = -1
            if (r2 >= r1) goto L2e
            android.view.View r2 = r5.getChildAt(r1)     // Catch: java.lang.Throwable -> L28
            int r3 = r2.getId()     // Catch: java.lang.Throwable -> L28
            r4 = 16909341(0x102041d, float:2.388018E-38)
            if (r3 != r4) goto L1b
            goto L2f
        L1b:
            boolean r3 = r2 instanceof android.view.ViewGroup     // Catch: java.lang.Throwable -> L28
            if (r3 == 0) goto L2b
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2     // Catch: java.lang.Throwable -> L28
            android.view.View r2 = findLastMessageTextViewById(r2)     // Catch: java.lang.Throwable -> L28
            if (r2 == 0) goto L2b
            goto L2f
        L28:
            r5 = move-exception
            r2 = r0
            goto L37
        L2b:
            int r1 = r1 + (-1)
            goto La
        L2e:
            r2 = r0
        L2f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L36
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)     // Catch: java.lang.Throwable -> L36
            goto L3f
        L36:
            r5 = move-exception
        L37:
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m10817constructorimpl(r5)
        L3f:
            java.lang.Throwable r5 = kotlin.Result.m10818exceptionOrNullimpl(r5)
            if (r5 == 0) goto L50
            java.lang.String r5 = "find view error"
            r1 = 8
            java.lang.String r3 = "Notification"
            java.lang.String r4 = "OplusNotificationHeaderViewWrapperExImp"
            com.oplusos.systemui.common.util.LogUtil.w$default(r3, r4, r5, r0, r1)
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.findLastMessageTextViewById(android.view.ViewGroup):android.view.View");
    }

    public static void setViewMarginEnd(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.getMarginEnd() == i) {
            return;
        }
        marginLayoutParams.setMarginEnd(i);
        view.setLayoutParams(marginLayoutParams);
    }

    public final void applyExpandedCanvasIconWithBadge(Drawable drawable, int i, int i2, String str) {
        CachingIconView cachingIconView;
        if (str != null) {
            ((NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class)).putHeaderIconBadgeDrawable(str, drawable);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper == null || (cachingIconView = notificationHeaderViewWrapper.mIcon) == null) {
            return;
        }
        int i3 = i + i2;
        cachingIconView.setClipToOutline(false);
        cachingIconView.setCropToPadding(false);
        cachingIconView.setBackground((Drawable) null);
        cachingIconView.setImageDrawable(drawable);
        drawable.setBounds(0, 0, i3, i3);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void bindAltExpandTarget(View view) {
        View view2 = this.boundAltExpandTarget;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.boundAltExpandTarget = view;
        view.setOnClickListener(this.rowClickListener);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void bindExpandButton(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            onClickListener = null;
        }
        view.setOnClickListener(onClickListener);
        view.setClickable(z);
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if ((notificationHeaderViewWrapper != null ? notificationHeaderViewWrapper.mNotificationHeader : null) == null || !z) {
            return;
        }
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null) {
            return;
        }
        view2.removeCallbacks(this.expandTouchDelegateRunnable);
        this.expandTouchDelegateParent = view2;
        this.expandTouchDelegateChild = view;
        view2.post(this.expandTouchDelegateRunnable);
    }

    public final void cleanOldResource() {
        View view = this.boundAltExpandTarget;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.boundAltExpandTarget = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v7, types: [T, android.graphics.drawable.Drawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getBadge(kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getBadge$1 r0 = (com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getBadge$1 r0 = new com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp$getBadge$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L4d
            if (r2 != r3) goto L46
            java.lang.Object r7 = r0.L$6
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            java.lang.Object r1 = r0.L$5
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r1 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r1
            java.lang.Object r1 = r0.L$4
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r0.L$3
            android.graphics.drawable.Icon r1 = (android.graphics.drawable.Icon) r1
            java.lang.Object r1 = r0.L$2
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r1 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r1
            java.lang.Object r1 = r0.L$1
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r1 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r1
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc0
        L46:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L4d:
            kotlin.jvm.internal.Ref$ObjectRef r8 = androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(r8)
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r2 = r7.getBase()
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r2 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r2
            if (r2 == 0) goto Lc3
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r2.mRow
            com.android.systemui.statusbar.notification.collection.NotificationEntry r5 = r4.getEntry()
            android.service.notification.StatusBarNotification r5 = r5.getSbn()
            android.app.Notification r5 = r5.getNotification()
            android.graphics.drawable.Icon r5 = r5.getSmallIcon()
            com.android.systemui.statusbar.notification.collection.NotificationEntry r4 = r4.getEntry()
            android.service.notification.StatusBarNotification r4 = r4.getSbn()
            java.lang.String r4 = r4.getPackageName()
            if (r5 == 0) goto L84
            android.content.Context r7 = r7.getContext()
            android.graphics.drawable.Drawable r7 = r5.loadDrawable(r7)
            r8.element = r7
            goto Lc3
        L84:
            java.lang.Class<com.android.systemui.statusbar.notification.collection.NotificationResolverEx> r7 = com.android.systemui.statusbar.notification.collection.NotificationResolverEx.class
            com.android.systemui.DependencyEx r6 = com.android.systemui.DependencyEx.sDependency
            java.lang.Object r7 = r6.getDependency(r7)
            com.android.systemui.statusbar.notification.collection.NotificationResolverEx r7 = (com.android.systemui.statusbar.notification.collection.NotificationResolverEx) r7
            r4.getClass()
            r0.L$0 = r8
            r0.L$1 = r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r6
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$3 = r5
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$4 = r5
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$5 = r2
            r0.L$6 = r8
            r2 = 0
            r0.I$0 = r2
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r7 = r7.getPackageIcon(r4, r0)
            if (r7 != r1) goto Lbd
            return r1
        Lbd:
            r0 = r8
            r8 = r7
            r7 = r0
        Lc0:
            r7.element = r8
            r8 = r0
        Lc3:
            T r7 = r8.element
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.getBadge(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public TransformState getCurrentState(int i, ViewTransformationHelper viewTransformationHelper) {
        View view = (View) viewTransformationHelper.mTransformedViews.get(Integer.valueOf(i));
        if (view == null || view.getVisibility() == 8 || !(view instanceof OplusGroupNotificationRowIconView)) {
            return null;
        }
        GroupIconTransformState groupIconTransformStateObtain = GroupIconTransformState.Companion.obtain();
        groupIconTransformStateObtain.initFrom(view, viewTransformationHelper);
        if (viewTransformationHelper.mKeysTransformingToSimilar.contains(Integer.valueOf(i))) {
            groupIconTransformStateObtain.setIsSameAsAnyView(true);
        }
        return groupIconTransformStateObtain;
    }

    public final OplusNotificationDateTimeView getDateView() {
        return this.dateView;
    }

    public final int getExpandButtonMarginLeft() {
        return this.expandButtonMarginLeft;
    }

    public final TextView getHeaderTextDivider() {
        return this.headerTextDivider;
    }

    public final TextView getHeaderTextSecondary() {
        return this.headerTextSecondary;
    }

    public final TextView getHeaderTextSecondaryDivider() {
        return this.headerTextSecondaryDivider;
    }

    public final MessagingLinearLayout getImageMessageContainer() {
        return this.imageMessageContainer;
    }

    public final Icon getLastIcon() {
        return this.lastIcon;
    }

    public final ImageView getMLabelIcon() {
        return this.mLabelIcon;
    }

    public final ImageView getMRightIcon() {
        return this.mRightIcon;
    }

    public final int getMeasuredWidthOrMeasure(View view, Boolean bool) {
        if (view.getMeasuredWidth() == 0 || Intrinsics.areEqual(bool, Boolean.TRUE)) {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        return view.getMeasuredWidth();
    }

    public final int getRightIconStartMargin() {
        return this.rightIconStartMargin;
    }

    public final int getRightIconWidth() {
        return this.rightIconWidth;
    }

    public final TextView getTimeDivider() {
        return this.timeDivider;
    }

    public final void hideRightIconForBadge() {
        View view;
        View viewFindViewById;
        ImageView imageView = this.mRightIcon;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper == null || (view = notificationHeaderViewWrapper.mView) == null || (viewFindViewById = view.findViewById(R.id.qwerty)) == null) {
            return;
        }
        setViewMarginEnd(0, viewFindViewById.findViewById(R.id.title));
        setViewMarginEnd(0, viewFindViewById.findViewById(R.id.vertical_double_arrow));
        setViewMarginEnd(0, viewFindViewById.findViewById(R.id.content_preview_image_2_large));
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = (NotificationHeaderViewWrapper) getBase();
        if ((notificationHeaderViewWrapper2 != null ? notificationHeaderViewWrapper2.mNotificationHeader : null) != null) {
            setViewMarginEnd(getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.oplus_notification_2025_margin), viewFindViewById);
        } else {
            setViewMarginEnd(0, viewFindViewById);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void initBind(ExpandableNotificationRow expandableNotificationRow) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.resolveHeaderViews();
            updateRecentlyAudiblyAlerted(expandableNotificationRow);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public boolean proxyOnContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        NotificationChildrenContainerExt ext;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper != null) {
            NotificationHeaderViewWrapper.AnonymousClass1 anonymousClass1 = notificationHeaderViewWrapper.mTransformationHelper;
            notificationHeaderViewWrapper.mIsLowPriority = expandableNotificationRow.getEntry().mRanking.isAmbient();
            notificationHeaderViewWrapper.mTransformLowPriorityTitle = (expandableNotificationRow.isChildInGroup() || expandableNotificationRow.mIsSummaryWithChildren) ? false : true;
            ArraySet<View> allTransformingViews = anonymousClass1.getAllTransformingViews();
            notificationHeaderViewWrapper.updateTransformedTypes();
            notificationHeaderViewWrapper.addRemainingTransformTypes$1();
            notificationHeaderViewWrapper.updateCropToPaddingForImageViews();
            Notification notification = expandableNotificationRow.getEntry().getSbn().getNotification();
            CachingIconView cachingIconView = notificationHeaderViewWrapper.mIcon;
            if (cachingIconView != null) {
                Pools.SimplePool simplePool = ImageTransformState.sInstancePool;
                cachingIconView.setTag(com.android.systemui.R.id.image_icon_tag, notification.getSmallIcon());
            }
            updateIconContentDescription();
            ArraySet<View> allTransformingViews2 = anonymousClass1.getAllTransformingViews();
            int size = allTransformingViews.size();
            for (int i = 0; i < size; i++) {
                View viewValueAt = allTransformingViews.valueAt(i);
                if (!allTransformingViews2.contains(viewValueAt)) {
                    anonymousClass1.resetTransformedView(viewValueAt);
                }
            }
            NotificationChildrenContainer childrenContainer = expandableNotificationRow.getChildrenContainer();
            if (childrenContainer != null && (ext = childrenContainer.getExt()) != null) {
                ext.updateChildrenContainerHeaderText();
            }
            updateRecentlyAudiblyAlerted(expandableNotificationRow);
        }
        return true;
    }

    public final void proxyUpdateTransformedTypes() {
        TextView textView;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper != null) {
            NotificationHeaderViewWrapper.AnonymousClass1 anonymousClass1 = notificationHeaderViewWrapper.mTransformationHelper;
            anonymousClass1.mTransformedViews.clear();
            anonymousClass1.mKeysTransformingToSimilar.clear();
            CachingIconView cachingIconView = notificationHeaderViewWrapper.mIcon;
            if (cachingIconView != null) {
                anonymousClass1.addTransformedView(0, cachingIconView);
            }
            NotificationExpandButton notificationExpandButton = notificationHeaderViewWrapper.mExpandButton;
            if (notificationExpandButton != null) {
                anonymousClass1.addTransformedView(6, notificationExpandButton);
            }
            if (notificationHeaderViewWrapper.mIsLowPriority && (textView = notificationHeaderViewWrapper.mHeaderText) != null) {
                anonymousClass1.addTransformedView(1, textView);
            }
            ImageView imageView = this.mLabelIcon;
            if (imageView != null) {
                anonymousClass1.addTransformedView(7, imageView);
            }
            notificationHeaderViewWrapper.addViewsTransformingToSimilar(notificationHeaderViewWrapper.mWorkProfileImage);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public boolean resetTransformedView(View view, TransformState.TransformInfo transformInfo) {
        if (!(view instanceof OplusGroupNotificationRowIconView)) {
            return false;
        }
        GroupIconTransformState groupIconTransformStateObtain = GroupIconTransformState.Companion.obtain();
        groupIconTransformStateObtain.initFrom(view, transformInfo);
        groupIconTransformStateObtain.setVisible(true, true);
        groupIconTransformStateObtain.recycle();
        return true;
    }

    public final void resolveChildInGroup(boolean z) throws Resources.NotFoundException {
        OplusNotificationTemplateViewWrapperEx oplusNotificationTemplateViewWrapperEx;
        View view;
        View view2;
        NotificationTemplateViewWrapper notificationTemplateViewWrapper;
        CachingIconView icon;
        View view3;
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper instanceof NotificationMessagingTemplateViewWrapper) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusNotificationHeaderViewWrapperExImp-->resolve margin block");
                return;
            }
            return;
        }
        if (!(notificationHeaderViewWrapper instanceof NotificationTemplateViewWrapper) || (oplusNotificationTemplateViewWrapperEx = ((NotificationTemplateViewWrapper) notificationHeaderViewWrapper).mTemplateViewWrapperEx) == null) {
            return;
        }
        OplusNotificationTemplateViewWrapperExImpl oplusNotificationTemplateViewWrapperExImpl = (OplusNotificationTemplateViewWrapperExImpl) oplusNotificationTemplateViewWrapperEx;
        oplusNotificationTemplateViewWrapperExImpl.isChildInGroup = z;
        if (!z) {
            NotificationTemplateViewWrapper notificationTemplateViewWrapper2 = (NotificationTemplateViewWrapper) oplusNotificationTemplateViewWrapperExImpl.getBase();
            if (((notificationTemplateViewWrapper2 == null || (expandableNotificationRow = notificationTemplateViewWrapper2.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null) ? null : entry.getDismissState()) == NotificationEntry.DismissState.DISMISSED) {
                return;
            }
        }
        NotificationTemplateViewWrapper notificationTemplateViewWrapper3 = (NotificationTemplateViewWrapper) oplusNotificationTemplateViewWrapperExImpl.getBase();
        ViewParent parent = (notificationTemplateViewWrapper3 == null || (view3 = notificationTemplateViewWrapper3.mView) == null) ? null : view3.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || viewGroup.getId() != com.android.systemui.R.id.expandedPublic) {
            if (!(oplusNotificationTemplateViewWrapperExImpl.getBase() instanceof NotificationConversationTemplateViewWrapper) && (notificationTemplateViewWrapper = (NotificationTemplateViewWrapper) oplusNotificationTemplateViewWrapperExImpl.getBase()) != null && (icon = notificationTemplateViewWrapper.getIcon()) != null) {
                icon.setVisibility(!z ? 0 : 8);
            }
            NotificationTemplateViewWrapper notificationTemplateViewWrapper4 = (NotificationTemplateViewWrapper) oplusNotificationTemplateViewWrapperExImpl.getBase();
            Object layoutParams = (notificationTemplateViewWrapper4 == null || (view2 = notificationTemplateViewWrapper4.mView) == null) ? null : view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            oplusNotificationTemplateViewWrapperExImpl.resolveActionsMargin(z);
            if (z) {
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginStart(oplusNotificationTemplateViewWrapperExImpl.getIconMargin());
                }
            } else if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
            }
            NotificationTemplateViewWrapper notificationTemplateViewWrapper5 = (NotificationTemplateViewWrapper) oplusNotificationTemplateViewWrapperExImpl.getBase();
            if (notificationTemplateViewWrapper5 == null || (view = notificationTemplateViewWrapper5.mView) == null) {
                return;
            }
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public final int resolveHeaderIconContentSizePx() {
        return getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_header_icon_content_size);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void resolveHeaderViewsPlus() throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper;
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2;
        ExpandableNotificationRow expandableNotificationRow2;
        String packageName;
        Drawable drawable;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawableMutate;
        ExpandableNotificationRow expandableNotificationRow3;
        NotificationEntry entry2;
        View view;
        ExpandableNotificationRow expandableNotificationRow4;
        ImageView imageView;
        ExpandableNotificationRow expandableNotificationRow5;
        NotificationHeaderView notificationHeader;
        TextView textView;
        TextView textView2;
        View view2;
        ExpandableNotificationRow expandableNotificationRow6;
        TextView textView3;
        ExpandableNotificationRow expandableNotificationRow7;
        ExpandableNotificationRow expandableNotificationRow8;
        NotificationEntry entry3;
        StatusBarNotification sbn;
        Notification notification;
        ExpandableNotificationRow expandableNotificationRow9;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper3;
        ExpandableNotificationRow expandableNotificationRow10;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper4;
        ExpandableNotificationRow expandableNotificationRow11;
        NotificationEntry entry4;
        OplusNotificationEntryEx ex;
        OplusNotificationEntryEx.McsInfo mcsInfo;
        ExpandableNotificationRow expandableNotificationRow12;
        NotificationEntry entry5;
        OplusNotificationDateTimeView oplusNotificationDateTimeView;
        Drawable oplusMcsIconRes;
        NotificationEntry entry6;
        ExpandableNotificationRow expandableNotificationRow13;
        NotificationEntry entry7;
        View view3;
        NotificationEntry entry8;
        StatusBarNotification sbn2;
        Notification notification2;
        OplusNotificationDateTimeView oplusNotificationDateTimeView2;
        NotificationEntry entry9;
        StatusBarNotification sbn3;
        Notification notification3;
        NotificationEntry entry10;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper5 = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper5 != null) {
            this.mPhisihingAlertImage = (ImageView) notificationHeaderViewWrapper5.mView.findViewById(R.id.search_bar);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper6 = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper6 != null) {
            this.timeDivider = (TextView) notificationHeaderViewWrapper6.mView.findViewById(R.id.zoom_fit_page);
            this.dateView = notificationHeaderViewWrapper6.mView.findViewById(R.id.zoomControls);
            this.headerTextDivider = (TextView) notificationHeaderViewWrapper6.mView.findViewById(R.id.keyguard_click_area);
            this.headerTextSecondary = (TextView) notificationHeaderViewWrapper6.mView.findViewById(R.id.keyguard_message_area);
            this.headerTextSecondaryDivider = (TextView) notificationHeaderViewWrapper6.mView.findViewById(R.id.knownSigner);
            this.rightIconWidth = getContext().getResources().getDimensionPixelSize(R.dimen.system_gestures_start_threshold);
            this.rightIconStartMargin = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.oplus_notification_right_icon_content_margin);
            this.imageMessageContainer = notificationHeaderViewWrapper6.mView.findViewById(R.id.find_prev);
            this.expandButtonMarginLeft = getContext().getResources().getDimensionPixelOffset(com.android.systemui.R.dimen.notification_expand_button_margin_left);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper7 = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper7 != null && notificationHeaderViewWrapper7.mAppNameText != null) {
            String multiAppName = OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(notificationHeaderViewWrapper7.mView.getContext().getUserId())) ? OplusMultiAppUtils.getMultiAppName(Integer.valueOf(notificationHeaderViewWrapper7.mView.getContext().getUserId()), notificationHeaderViewWrapper7.mView.getContext().getPackageName()) : null;
            Context context = notificationHeaderViewWrapper7.mView.getContext();
            PackageManager packageManager = context != null ? context.getPackageManager() : null;
            ExpandableNotificationRow expandableNotificationRow14 = notificationHeaderViewWrapper7.mRow;
            String mcsCustomProperty = MCSUtil.getMcsCustomProperty(packageManager, (expandableNotificationRow14 == null || (entry10 = expandableNotificationRow14.getEntry()) == null) ? null : entry10.getSbn(), "isSupportMcsCustomAppName", "oplus_mcs_custom_name");
            if (!TextUtils.isEmpty(mcsCustomProperty)) {
                multiAppName = mcsCustomProperty;
            }
            if (!TextUtils.isEmpty(multiAppName)) {
                notificationHeaderViewWrapper7.mAppNameText.setText(multiAppName);
            }
        }
        updateIconContentDescription();
        updateHeaderTopLineMargin();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper8 = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper8 != null) {
            ExpandableNotificationRow expandableNotificationRow15 = notificationHeaderViewWrapper8.mRow;
            int couiColorPrimaryNeutral = NotificationColorUtil.getCouiColorPrimaryNeutral(getContext());
            int couiColorSecondaryNeutral = NotificationColorUtil.getCouiColorSecondaryNeutral(getContext());
            boolean zIsColorized = (expandableNotificationRow15 == null || (entry9 = expandableNotificationRow15.getEntry()) == null || (sbn3 = entry9.getSbn()) == null || (notification3 = sbn3.getNotification()) == null) ? false : notification3.isColorized();
            TextView textView4 = notificationHeaderViewWrapper8.mAppNameText;
            if (textView4 != null) {
                if (zIsColorized) {
                    couiColorPrimaryNeutral = textView4.getTextColors().getDefaultColor();
                }
                notificationHeaderViewWrapper8.mAppNameText.setTextColor(couiColorPrimaryNeutral);
            }
            TextView textView5 = notificationHeaderViewWrapper8.mHeaderText;
            if (textView5 != null) {
                textView5.setTextColor(couiColorPrimaryNeutral);
            }
            TextView textView6 = this.headerTextDivider;
            if (textView6 != null) {
                textView6.setTextColor(couiColorPrimaryNeutral);
            }
            TextView textView7 = this.headerTextSecondary;
            if (textView7 != null) {
                textView7.setTextColor(couiColorPrimaryNeutral);
            }
            TextView textView8 = this.headerTextSecondaryDivider;
            if (textView8 != null) {
                textView8.setTextColor(couiColorPrimaryNeutral);
            }
            TextView textView9 = this.timeDivider;
            if (textView9 != null) {
                textView9.setTextColor(couiColorPrimaryNeutral);
            }
            if (expandableNotificationRow15 != null && (entry8 = expandableNotificationRow15.getEntry()) != null && (sbn2 = entry8.getSbn()) != null && (notification2 = sbn2.getNotification()) != null && !notification2.isColorized() && (oplusNotificationDateTimeView2 = this.dateView) != null) {
                oplusNotificationDateTimeView2.setTextColor(couiColorSecondaryNeutral);
            }
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper9 = (NotificationHeaderViewWrapper) getBase();
        ImageView imageView2 = (notificationHeaderViewWrapper9 == null || (view3 = notificationHeaderViewWrapper9.mView) == null) ? null : (ImageView) view3.findViewById(R.id.stateHidden);
        this.mRightIcon = imageView2;
        ViewGroup.LayoutParams layoutParams = imageView2 != null ? imageView2.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        float f = Resources.getSystem().getConfiguration().fontScale;
        if (marginLayoutParams != null) {
            if (this.rightIconTopMargin == null) {
                this.rightIconTopMargin = Integer.valueOf(marginLayoutParams.topMargin);
            }
            if (this.rightIconTopMargin != null) {
                marginLayoutParams.topMargin = (int) (r4.intValue() * f);
                ImageView imageView3 = this.mRightIcon;
                if (imageView3 != null) {
                    imageView3.setLayoutParams(marginLayoutParams);
                }
            }
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper10 = (NotificationHeaderViewWrapper) getBase();
        OplusNotificationEntryEx ex2 = (notificationHeaderViewWrapper10 == null || (expandableNotificationRow13 = notificationHeaderViewWrapper10.mRow) == null || (entry7 = expandableNotificationRow13.getEntry()) == null) ? null : entry7.getEx();
        OplusNotificationEntryExImpl oplusNotificationEntryExImpl = ex2 instanceof OplusNotificationEntryExImpl ? (OplusNotificationEntryExImpl) ex2 : null;
        if ((oplusNotificationEntryExImpl != null ? oplusNotificationEntryExImpl.getOplusMcsIconRes() : null) != null) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper11 = (NotificationHeaderViewWrapper) getBase();
            if (notificationHeaderViewWrapper11 != null) {
                ExpandableNotificationRow expandableNotificationRow16 = notificationHeaderViewWrapper11.mRow;
                OplusNotificationEntryEx ex3 = (expandableNotificationRow16 == null || (entry6 = expandableNotificationRow16.getEntry()) == null) ? null : entry6.getEx();
                if ((ex3 instanceof OplusNotificationEntryExImpl) && (oplusMcsIconRes = ((OplusNotificationEntryExImpl) ex3).getOplusMcsIconRes()) != null) {
                    BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain().getImmediate(), null, new OplusNotificationHeaderViewWrapperExImp$updateIconForMcs$1$1$1(this, oplusMcsIconRes, null), 2);
                }
            }
            FlavorTwoFeatureOption.INSTANCE.getClass();
            if (FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC()) {
                updateIconRoundness(updateIconColor());
            } else {
                updateIconRoundness(false);
                updateIconColor();
            }
            oplusNotificationHeaderViewWrapperExImp = this;
        } else {
            ImageView imageView4 = this.mRightIcon;
            if (imageView4 == null || imageView4.getDrawable() == null || (notificationHeaderViewWrapper2 = (NotificationHeaderViewWrapper) getBase()) == null || (expandableNotificationRow2 = notificationHeaderViewWrapper2.mRow) == null || (packageName = expandableNotificationRow2.getEntry().getSbn().getPackageName()) == null || !NotificationIconBadgePackages.Companion.getInstance().contains(packageName)) {
                oplusNotificationHeaderViewWrapperExImp = this;
                notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                if (notificationHeaderViewWrapper != null && (expandableNotificationRow = notificationHeaderViewWrapper.mRow) != null && (entry = expandableNotificationRow.getEntry()) != null) {
                    BuildersKt.launch$default(oplusNotificationHeaderViewWrapperExImp.coroutineScope, Dispatchers.getMain().getImmediate(), null, new OplusNotificationHeaderViewWrapperExImp$updateSharedHeaderIcon$1$1(entry, oplusNotificationHeaderViewWrapperExImp, notificationHeaderViewWrapper, null), 2);
                }
            } else {
                String strM = CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(expandableNotificationRow2.getEntry().getKey(), "|", packageName);
                int iResolveHeaderIconContentSizePx = resolveHeaderIconContentSizePx();
                int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_header_icon_badge_overflow);
                Drawable headerIconBadgeDrawable = ((NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class)).getHeaderIconBadgeDrawable(strM);
                if (headerIconBadgeDrawable != null) {
                    applyExpandedCanvasIconWithBadge(headerIconBadgeDrawable, iResolveHeaderIconContentSizePx, dimensionPixelSize, null);
                    hideRightIconForBadge();
                    oplusNotificationHeaderViewWrapperExImp = this;
                } else {
                    ImageView imageView5 = this.mRightIcon;
                    if (imageView5 != null && (drawable = imageView5.getDrawable()) != null && (constantState = drawable.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null && (drawableMutate = drawableNewDrawable.mutate()) != null) {
                        oplusNotificationHeaderViewWrapperExImp = this;
                        BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain().getImmediate(), null, new OplusNotificationHeaderViewWrapperExImp$scheduleApplyIconWithBadge$1(oplusNotificationHeaderViewWrapperExImp, strM, expandableNotificationRow2, drawableMutate, null), 2);
                    }
                    oplusNotificationHeaderViewWrapperExImp = this;
                    notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                    if (notificationHeaderViewWrapper != null) {
                        BuildersKt.launch$default(oplusNotificationHeaderViewWrapperExImp.coroutineScope, Dispatchers.getMain().getImmediate(), null, new OplusNotificationHeaderViewWrapperExImp$updateSharedHeaderIcon$1$1(entry, oplusNotificationHeaderViewWrapperExImp, notificationHeaderViewWrapper, null), 2);
                    }
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    NotificationHeaderViewWrapper notificationHeaderViewWrapper12 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                    MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("Update IconWithBadge! Key =", (notificationHeaderViewWrapper12 == null || (expandableNotificationRow3 = notificationHeaderViewWrapper12.mRow) == null || (entry2 = expandableNotificationRow3.getEntry()) == null) ? null : NotificationUtilsKt.getLogKeyNonNull(entry2), "OplusNotificationHeaderViewWrapperExImp-->", "SystemUi--Notification");
                }
            }
        }
        if (OplusNotificationUtil.isSpecialHeightLanguage() && (oplusNotificationDateTimeView = oplusNotificationHeaderViewWrapperExImp.dateView) != null) {
            oplusNotificationDateTimeView.setIncludeFontPadding(true);
            oplusNotificationDateTimeView.setElegantTextHeight(false);
        }
        CommercialBlackListManager companion = CommercialBlackListManager.Companion.getInstance(oplusNotificationHeaderViewWrapperExImp.getContext());
        NotificationHeaderViewWrapper notificationHeaderViewWrapper13 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
        int i = (companion.isInBlackList((notificationHeaderViewWrapper13 == null || (expandableNotificationRow12 = notificationHeaderViewWrapper13.mRow) == null || (entry5 = expandableNotificationRow12.getEntry()) == null) ? null : entry5.getSbn()) || !((notificationHeaderViewWrapper4 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase()) == null || (expandableNotificationRow11 = notificationHeaderViewWrapper4.mRow) == null || (entry4 = expandableNotificationRow11.getEntry()) == null || (ex = entry4.getEx()) == null || (mcsInfo = ex.getMcsInfo()) == null || !mcsInfo.getHideTime())) ? 8 : 0;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper14 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
        boolean z = (notificationHeaderViewWrapper14 == null || (expandableNotificationRow9 = notificationHeaderViewWrapper14.mRow) == null || !expandableNotificationRow9.mIsSummaryWithChildren || (notificationHeaderViewWrapper3 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase()) == null || (expandableNotificationRow10 = notificationHeaderViewWrapper3.mRow) == null || !expandableNotificationRow10.isGroupExpanded()) ? false : true;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper15 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
        if ((notificationHeaderViewWrapper15 == null || (expandableNotificationRow8 = notificationHeaderViewWrapper15.mRow) == null || (entry3 = expandableNotificationRow8.getEntry()) == null || (sbn = entry3.getSbn()) == null || (notification = sbn.getNotification()) == null || !notification.isStyle(Notification.CallStyle.class)) && !z) {
            OplusNotificationDateTimeView oplusNotificationDateTimeView3 = oplusNotificationHeaderViewWrapperExImp.dateView;
            if (oplusNotificationDateTimeView3 != null) {
                oplusNotificationDateTimeView3.setVisibility(i);
            }
            TextView textView10 = oplusNotificationHeaderViewWrapperExImp.timeDivider;
            if (textView10 != null) {
                textView10.setVisibility(i);
            }
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper16 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
        if (notificationHeaderViewWrapper16 != null && (expandableNotificationRow5 = notificationHeaderViewWrapper16.mRow) != null && expandableNotificationRow5.isChildInGroup()) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper17 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
            ExpandableNotificationRow notificationParent = (notificationHeaderViewWrapper17 == null || (expandableNotificationRow7 = notificationHeaderViewWrapper17.mRow) == null) ? null : expandableNotificationRow7.getNotificationParent();
            if ((notificationParent != null ? notificationParent.getNotificationViewWrapper() : null) != null && (notificationHeader = notificationParent.getNotificationViewWrapper().getNotificationHeader()) != null && (textView = (TextView) notificationHeader.findViewById(R.id.centerInside)) != null) {
                NotificationHeaderViewWrapper notificationHeaderViewWrapper18 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                if ((notificationHeaderViewWrapper18 != null ? notificationHeaderViewWrapper18.mAppNameText : null) != null) {
                    CharSequence text = textView.getText();
                    NotificationHeaderViewWrapper notificationHeaderViewWrapper19 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                    if (Intrinsics.areEqual(text, (notificationHeaderViewWrapper19 == null || (textView3 = notificationHeaderViewWrapper19.mAppNameText) == null) ? null : textView3.getText())) {
                        NotificationHeaderViewWrapper notificationHeaderViewWrapper20 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                        NotificationContentView publicLayout = (notificationHeaderViewWrapper20 == null || (expandableNotificationRow6 = notificationHeaderViewWrapper20.mRow) == null) ? null : expandableNotificationRow6.getPublicLayout();
                        NotificationHeaderViewWrapper notificationHeaderViewWrapper21 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                        if (!Intrinsics.areEqual(publicLayout, (notificationHeaderViewWrapper21 == null || (view2 = notificationHeaderViewWrapper21.mView) == null) ? null : view2.getParent()) && (textView2 = oplusNotificationHeaderViewWrapperExImp.timeDivider) != null) {
                            textView2.setVisibility(8);
                        }
                    }
                }
            }
        }
        oplusNotificationHeaderViewWrapperExImp.resolveNotificationTopIcon();
        if (((NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase()) != null) {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            if (FlavorTwoFeatureOption.isFlavorTwoDeviceExp()) {
                int i2 = FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC() ? com.android.systemui.R.drawable.oplus_notification_small_icon_roundbg_circle : com.android.systemui.R.drawable.oplus_notification_large_icon_outline_oneplus;
                ImageView imageView6 = oplusNotificationHeaderViewWrapperExImp.mRightIcon;
                if (imageView6 != null) {
                    imageView6.setBackground(oplusNotificationHeaderViewWrapperExImp.getContext().getDrawable(i2));
                }
                ImageView imageView7 = oplusNotificationHeaderViewWrapperExImp.mRightIcon;
                if (imageView7 != null) {
                    imageView7.setClipToOutline(true);
                }
                ImageView imageView8 = oplusNotificationHeaderViewWrapperExImp.mRightIcon;
                if (imageView8 != null) {
                    imageView8.invalidateOutline();
                }
            }
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper22 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
        if (notificationHeaderViewWrapper22 != null) {
            ExpandableNotificationRow expandableNotificationRow17 = notificationHeaderViewWrapper22.mRow;
            if (oplusNotificationHeaderViewWrapperExImp.mLabelIcon == null) {
                Context context2 = oplusNotificationHeaderViewWrapperExImp.getContext();
                oplusNotificationHeaderViewWrapperExImp.mLabelIcon = new ImageView(context2);
                int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_header_label_size);
                int dimensionPixelSize3 = context2.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_header_label_child_margin);
                int dimensionPixelSize4 = context2.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.notification_header_label_parent_margin);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
                if (expandableNotificationRow17 == null || expandableNotificationRow17.getAttachedChildren() != null) {
                    layoutParams2.setMarginEnd(dimensionPixelSize4);
                } else {
                    layoutParams2.setMarginEnd(dimensionPixelSize3);
                    OplusNotificationEntryEx ex4 = expandableNotificationRow17.getEntry().getEx();
                    if ((ex4 instanceof OplusNotificationEntryExImpl) && (imageView = oplusNotificationHeaderViewWrapperExImp.mLabelIcon) != null) {
                        imageView.setImageDrawable(((OplusNotificationEntryExImpl) ex4).getOplusLabel());
                    }
                }
                ImageView imageView9 = oplusNotificationHeaderViewWrapperExImp.mLabelIcon;
                if (imageView9 != null) {
                    imageView9.setLayoutParams(layoutParams2);
                }
                ImageView imageView10 = oplusNotificationHeaderViewWrapperExImp.mLabelIcon;
                if (imageView10 != null) {
                    imageView10.setScaleType(ImageView.ScaleType.FIT_XY);
                }
                ImageView imageView11 = oplusNotificationHeaderViewWrapperExImp.mLabelIcon;
                if (imageView11 != null) {
                    imageView11.setVisibility(8);
                }
                NotificationHeaderViewWrapper notificationHeaderViewWrapper23 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                NotificationContentView publicLayout2 = (notificationHeaderViewWrapper23 == null || (expandableNotificationRow4 = notificationHeaderViewWrapper23.mRow) == null) ? null : expandableNotificationRow4.getPublicLayout();
                NotificationHeaderViewWrapper notificationHeaderViewWrapper24 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase();
                if (!Intrinsics.areEqual(publicLayout2, (notificationHeaderViewWrapper24 == null || (view = notificationHeaderViewWrapper24.mView) == null) ? null : view.getParent())) {
                    OplusNotificationDateTimeView oplusNotificationDateTimeView4 = oplusNotificationHeaderViewWrapperExImp.dateView;
                    Object parent = oplusNotificationDateTimeView4 != null ? oplusNotificationDateTimeView4.getParent() : null;
                    LinearLayout linearLayout = parent instanceof LinearLayout ? (LinearLayout) parent : null;
                    if (linearLayout != null) {
                        linearLayout.addView(oplusNotificationHeaderViewWrapperExImp.mLabelIcon, 0);
                    }
                }
            } else {
                OplusNotificationEntryEx ex5 = expandableNotificationRow17.getEntry().getEx();
                boolean z2 = ex5 instanceof OplusNotificationEntryExImpl;
                ImageView imageView12 = oplusNotificationHeaderViewWrapperExImp.mLabelIcon;
                if (z2) {
                    if (imageView12 != null) {
                        imageView12.setImageDrawable(((OplusNotificationEntryExImpl) ex5).getOplusLabel());
                    }
                    Drawable oplusLabel = ((OplusNotificationEntryExImpl) ex5).getOplusLabel();
                    ImageView imageView13 = oplusNotificationHeaderViewWrapperExImp.mLabelIcon;
                    if (oplusLabel == null) {
                        if (imageView13 != null) {
                            imageView13.setVisibility(8);
                        }
                    } else if (imageView13 != null) {
                        imageView13.setVisibility(0);
                    }
                } else if (imageView12 != null) {
                    imageView12.setVisibility(8);
                }
            }
        }
        OplusNotificationDateTimeView oplusNotificationDateTimeView5 = oplusNotificationHeaderViewWrapperExImp.dateView;
        if (oplusNotificationDateTimeView5 instanceof com.oplus.systemui.notification.row.widget.OplusNotificationDateTimeView) {
            OplusNotificationHeaderViewWrapperExImp$$ExternalSyntheticLambda0 oplusNotificationHeaderViewWrapperExImp$$ExternalSyntheticLambda0 = new OplusNotificationHeaderViewWrapperExImp$$ExternalSyntheticLambda0();
            oplusNotificationHeaderViewWrapperExImp$$ExternalSyntheticLambda0.f$0 = oplusNotificationHeaderViewWrapperExImp;
            VarHandle.storeStoreFence();
            ((com.oplus.systemui.notification.row.widget.OplusNotificationDateTimeView) oplusNotificationDateTimeView5).setOnUpdateListener(oplusNotificationHeaderViewWrapperExImp$$ExternalSyntheticLambda0);
        }
    }

    public final void resolveNotificationTopIcon() {
        NotificationTopListManage notificationTopListManageNewInstance;
        Drawable drawable;
        ExpandableNotificationRow expandableNotificationRow;
        NotificationEntry entry;
        StatusBarNotification sbn;
        ExpandableNotificationRow expandableNotificationRow2;
        NotificationEntry entry2;
        StatusBarNotification sbn2;
        Context context = getContext();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        String packageName = (notificationHeaderViewWrapper == null || (expandableNotificationRow2 = notificationHeaderViewWrapper.mRow) == null || (entry2 = expandableNotificationRow2.getEntry()) == null || (sbn2 = entry2.getSbn()) == null) ? null : sbn2.getPackageName();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = (NotificationHeaderViewWrapper) getBase();
        Integer numValueOf = (notificationHeaderViewWrapper2 == null || (expandableNotificationRow = notificationHeaderViewWrapper2.mRow) == null || (entry = expandableNotificationRow.getEntry()) == null || (sbn = entry.getSbn()) == null) ? null : Integer.valueOf(sbn.getUid());
        if (packageName == null || numValueOf == null) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion() || (notificationTopListManageNewInstance = NotificationTopListManage.Companion.newInstance(context)) == null) {
            return;
        }
        if (!((NotificationTopListManageImpl) notificationTopListManageNewInstance).isNotificationTop(packageName, numValueOf)) {
            OplusNotificationDateTimeView oplusNotificationDateTimeView = this.dateView;
            if (oplusNotificationDateTimeView != null) {
                oplusNotificationDateTimeView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        this.notificationTopIcon = AppCompatResources.getDrawable(context, com.android.systemui.R.drawable.notification_top_icon);
        Resources resources = getContext().getResources();
        Integer numValueOf2 = resources != null ? Integer.valueOf(resources.getDimensionPixelOffset(com.android.systemui.R.dimen.notification_top_icon_width)) : null;
        Resources resources2 = getContext().getResources();
        Integer numValueOf3 = resources2 != null ? Integer.valueOf(resources2.getDimensionPixelOffset(com.android.systemui.R.dimen.notification_top_icon_height)) : null;
        if (numValueOf3 != null && numValueOf2 != null && (drawable = this.notificationTopIcon) != null) {
            drawable.setBounds(0, 0, numValueOf2.intValue(), numValueOf3.intValue());
        }
        OplusNotificationDateTimeView oplusNotificationDateTimeView2 = this.dateView;
        if (oplusNotificationDateTimeView2 != null) {
            Drawable drawable2 = this.notificationTopIcon;
            if (drawable2 != null) {
                drawable2.setColorFilter(new PorterDuffColorFilter(oplusNotificationDateTimeView2.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
            }
            boolean zIsRtl = DeviceUtil.isRtl();
            Drawable drawable3 = this.notificationTopIcon;
            if (zIsRtl) {
                oplusNotificationDateTimeView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable3, (Drawable) null);
            } else {
                oplusNotificationDateTimeView2.setCompoundDrawablesWithIntrinsicBounds(drawable3, (Drawable) null, (Drawable) null, (Drawable) null);
            }
            Resources resources3 = getContext().getResources();
            if (resources3 != null) {
                oplusNotificationDateTimeView2.setCompoundDrawablePadding(resources3.getDimensionPixelOffset(com.android.systemui.R.dimen.notification_top_icon_padding));
            }
        }
    }

    public final void setDateView(OplusNotificationDateTimeView oplusNotificationDateTimeView) {
        this.dateView = oplusNotificationDateTimeView;
    }

    public final void setExpandButtonMarginLeft(int i) {
        this.expandButtonMarginLeft = i;
    }

    public final void setHeaderTextDivider(TextView textView) {
        this.headerTextDivider = textView;
    }

    public final void setHeaderTextSecondary(TextView textView) {
        this.headerTextSecondary = textView;
    }

    public final void setHeaderTextSecondaryDivider(TextView textView) {
        this.headerTextSecondaryDivider = textView;
    }

    public final void setImageMessageContainer(MessagingLinearLayout messagingLinearLayout) {
        this.imageMessageContainer = messagingLinearLayout;
    }

    public void setIsChildInGroup(boolean z) {
        resolveChildInGroup(z);
    }

    public final void setLastIcon(Icon icon) {
        this.lastIcon = icon;
    }

    public final void setMLabelIcon(ImageView imageView) {
        this.mLabelIcon = imageView;
    }

    public final void setMRightIcon(ImageView imageView) {
        this.mRightIcon = imageView;
    }

    public final void setRightIconStartMargin(int i) {
        this.rightIconStartMargin = i;
    }

    public final void setRightIconWidth(int i) {
        this.rightIconWidth = i;
    }

    public final void setTimeDivider(TextView textView) {
        this.timeDivider = textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setUpdateExpandability(boolean r5) {
        /*
            r4 = this;
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r0 = r4.getBase()
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r0 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r0
            r1 = 0
            if (r0 == 0) goto L2e
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r2 = r0.mRow
            if (r2 == 0) goto L21
            com.android.systemui.statusbar.notification.collection.NotificationEntry r2 = r2.getEntry()
            if (r2 == 0) goto L21
            com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx r2 = r2.getEx()
            if (r2 == 0) goto L21
            com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl r2 = (com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl) r2
            boolean r2 = r2.isOldWrapper
            r3 = 1
            if (r2 != r3) goto L21
            goto L22
        L21:
            r3 = r1
        L22:
            if (r5 == 0) goto L2f
            com.android.internal.widget.NotificationExpandButton r0 = r0.mExpandButton
            if (r0 == 0) goto L2f
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r2)
            goto L2f
        L2e:
            r3 = r1
        L2f:
            android.widget.ImageView r4 = r4.mLabelIcon
            if (r4 == 0) goto L42
            if (r5 == 0) goto L37
            if (r3 == 0) goto L3d
        L37:
            android.graphics.drawable.Drawable r5 = r4.getDrawable()
            if (r5 != 0) goto L3f
        L3d:
            r1 = 8
        L3f:
            r4.setVisibility(r1)
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.setUpdateExpandability(boolean):void");
    }

    public final void updateExpandButtonContainerParams(int i, int i2, int i3, View view, boolean z) {
        View expandButton;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper;
        View expandButton2;
        NotificationTopLineView notificationTopLineView;
        if (z) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = (NotificationHeaderViewWrapper) getBase();
            int top = ((notificationHeaderViewWrapper2 == null || (notificationTopLineView = notificationHeaderViewWrapper2.mNotificationTopLine) == null) ? 0 : notificationTopLineView.getTop()) - view.getTop();
            if (top <= 0 || (notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase()) == null || (expandButton2 = notificationHeaderViewWrapper.getExpandButton()) == null) {
                return;
            }
            expandButton2.setPaddingRelative(expandButton2.getPaddingStart(), top, expandButton2.getPaddingEnd(), expandButton2.getPaddingBottom());
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (layoutParams2.gravity != i) {
                layoutParams2.gravity = i;
                layoutParams2.topMargin = i2;
                view.setLayoutParams(layoutParams);
                NotificationHeaderViewWrapper notificationHeaderViewWrapper3 = (NotificationHeaderViewWrapper) getBase();
                if (notificationHeaderViewWrapper3 == null || (expandButton = notificationHeaderViewWrapper3.getExpandButton()) == null) {
                    return;
                }
                expandButton.setPaddingRelative(expandButton.getPaddingStart(), i3, expandButton.getPaddingEnd(), expandButton.getPaddingBottom());
            }
        }
    }

    public void updateHeaderTopLineMargin() {
        NotificationTopLineView notificationTopLineView;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper;
        View expandButton;
        OplusNotificationHeaderViewWrapperExImp oplusNotificationHeaderViewWrapperExImp;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2;
        View expandButton2;
        NotifSection section;
        View expandButton3;
        NotificationContentView privateLayout;
        View view;
        FrameLayout frameLayout;
        View view2;
        View view3;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper3;
        NotificationExpandButton notificationExpandButton;
        int i;
        View view4;
        NotificationTopLineView notificationTopLineView2;
        View view5;
        View view6;
        CharSequence text;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper4;
        ExpandableNotificationRow expandableNotificationRow;
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        View view7;
        ExpandableNotificationRow expandableNotificationRow2;
        View view8;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper5 = (NotificationHeaderViewWrapper) getBase();
        ViewGroup.LayoutParams layoutParams = null;
        TextView textView = (notificationHeaderViewWrapper5 == null || (view8 = notificationHeaderViewWrapper5.mView) == null) ? null : (TextView) view8.findViewById(R.id.title);
        NotificationHeaderViewWrapper notificationHeaderViewWrapper6 = (NotificationHeaderViewWrapper) getBase();
        NotificationContentView publicLayout = (notificationHeaderViewWrapper6 == null || (expandableNotificationRow2 = notificationHeaderViewWrapper6.mRow) == null) ? null : expandableNotificationRow2.getPublicLayout();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper7 = (NotificationHeaderViewWrapper) getBase();
        boolean zAreEqual = Intrinsics.areEqual(publicLayout, (notificationHeaderViewWrapper7 == null || (view7 = notificationHeaderViewWrapper7.mView) == null) ? null : view7.getParent());
        if (zAreEqual && textView != null && (text = textView.getText()) != null && text.length() == 0 && (notificationHeaderViewWrapper4 = (NotificationHeaderViewWrapper) getBase()) != null && (expandableNotificationRow = notificationHeaderViewWrapper4.mRow) != null && (oplusExpandableNotificationRowEx = expandableNotificationRow.mRowEx) != null) {
            ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).updateEncryptPublicContentView();
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper8 = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper8 == null || (notificationTopLineView = notificationHeaderViewWrapper8.mNotificationTopLine) == null || (notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase()) == null || (expandButton = notificationHeaderViewWrapper.getExpandButton()) == null) {
            return;
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper9 = (NotificationHeaderViewWrapper) getBase();
        int measuredHeight = 0;
        if ((notificationHeaderViewWrapper9 != null ? notificationHeaderViewWrapper9.mNotificationHeader : null) == null && (notificationHeaderViewWrapper3 = (NotificationHeaderViewWrapper) getBase()) != null && (notificationExpandButton = notificationHeaderViewWrapper3.mExpandButton) != null) {
            OplusNotificationDateTimeView oplusNotificationDateTimeView = this.dateView;
            int measuredWidthOrMeasure = getMeasuredWidthOrMeasure(notificationExpandButton, oplusNotificationDateTimeView != null ? Boolean.valueOf(oplusNotificationDateTimeView.isLayoutRequested()) : null);
            ViewGroup.LayoutParams layoutParams2 = notificationTopLineView.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int marginEnd = marginLayoutParams != null ? marginLayoutParams.getMarginEnd() : 0;
            NotificationHeaderViewWrapper notificationHeaderViewWrapper10 = (NotificationHeaderViewWrapper) getBase();
            boolean zEquals = "media".equals((notificationHeaderViewWrapper10 == null || (view6 = notificationHeaderViewWrapper10.mView) == null) ? null : view6.getTag());
            NotificationHeaderViewWrapper notificationHeaderViewWrapper11 = (NotificationHeaderViewWrapper) getBase();
            if (SystemDialogReceiver.REASON_CALL.equals((notificationHeaderViewWrapper11 == null || (view5 = notificationHeaderViewWrapper11.mView) == null) ? null : view5.getTag()) || zEquals || (i = measuredWidthOrMeasure - marginEnd) < 0) {
                i = 0;
            }
            boolean zIsRtl = DeviceUtil.isRtl();
            if (notificationTopLineView.getPaddingRight() != i || (zIsRtl && notificationTopLineView.getPaddingLeft() != i)) {
                if (zIsRtl) {
                    notificationTopLineView.setPadding(i, notificationTopLineView.getPaddingTop(), notificationTopLineView.getPaddingRight(), notificationTopLineView.getPaddingBottom());
                } else {
                    notificationTopLineView.setPadding(notificationTopLineView.getPaddingLeft(), notificationTopLineView.getPaddingTop(), i, notificationTopLineView.getPaddingBottom());
                }
                NotificationHeaderViewWrapper notificationHeaderViewWrapper12 = (NotificationHeaderViewWrapper) getBase();
                if (((notificationHeaderViewWrapper12 == null || (notificationTopLineView2 = notificationHeaderViewWrapper12.mNotificationTopLine) == null) ? null : (TextView) notificationTopLineView2.findViewById(R.id.title)) != null) {
                    return;
                }
                NotificationHeaderViewWrapper notificationHeaderViewWrapper13 = (NotificationHeaderViewWrapper) getBase();
                TextView textView2 = (notificationHeaderViewWrapper13 == null || (view4 = notificationHeaderViewWrapper13.mView) == null) ? null : (TextView) view4.findViewById(R.id.title);
                if (textView2 != null) {
                    textView2.setPaddingRelative(textView2.getPaddingStart(), textView2.getPaddingTop(), i, textView2.getPaddingBottom());
                }
            }
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper14 = (NotificationHeaderViewWrapper) getBase();
        View view9 = notificationHeaderViewWrapper14 != null ? notificationHeaderViewWrapper14.mView : null;
        View viewFindLastMessageTextViewById = findLastMessageTextViewById(view9 instanceof ViewGroup ? (ViewGroup) view9 : null);
        boolean z = (viewFindLastMessageTextViewById instanceof ImageView) && ((ImageView) viewFindLastMessageTextViewById).getDrawable() != null;
        ImageView imageView = this.mRightIcon;
        boolean z2 = !(imageView == null || imageView.getDrawable() == null) || z;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper15 = (NotificationHeaderViewWrapper) getBase();
        View viewFindViewById = (notificationHeaderViewWrapper15 == null || (view3 = notificationHeaderViewWrapper15.mView) == null) ? null : view3.findViewById(R.id.qwerty);
        if (zAreEqual) {
            return;
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper16 = (NotificationHeaderViewWrapper) getBase();
        View viewFindViewById2 = (notificationHeaderViewWrapper16 == null || (view2 = notificationHeaderViewWrapper16.mView) == null) ? null : view2.findViewById(R.id.queryRewriteFromData);
        NotificationHeaderViewWrapper notificationHeaderViewWrapper17 = (NotificationHeaderViewWrapper) getBase();
        View view10 = (notificationHeaderViewWrapper17 == null || (view = notificationHeaderViewWrapper17.mView) == null || (frameLayout = (FrameLayout) view.findViewById(R.id.hdpi)) == null) ? expandButton : frameLayout;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper18 = (NotificationHeaderViewWrapper) getBase();
        boolean z3 = (notificationHeaderViewWrapper18 != null ? notificationHeaderViewWrapper18.mNotificationHeader : null) != null;
        if (viewFindViewById2 != null) {
            if (this.expandButtonContainerMarginTop == 0) {
                ViewGroup.LayoutParams layoutParams3 = view10.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                this.expandButtonContainerMarginTop = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
            }
            if (this.expandButtonPaddingTop == 0) {
                this.expandButtonPaddingTop = expandButton.getPaddingTop();
            }
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper19 = (NotificationHeaderViewWrapper) getBase();
        ExpandableNotificationRow expandableNotificationRow3 = notificationHeaderViewWrapper19 != null ? notificationHeaderViewWrapper19.mRow : null;
        View contractedChild = (expandableNotificationRow3 == null || (privateLayout = expandableNotificationRow3.getPrivateLayout()) == null) ? null : privateLayout.getContractedChild();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper20 = (NotificationHeaderViewWrapper) getBase();
        boolean z4 = contractedChild == (notificationHeaderViewWrapper20 != null ? notificationHeaderViewWrapper20.mView : null);
        NotificationHeaderViewWrapper notificationHeaderViewWrapper21 = (NotificationHeaderViewWrapper) getBase();
        boolean z5 = ((notificationHeaderViewWrapper21 != null ? notificationHeaderViewWrapper21.mView : null) instanceof NotificationHeaderView) && (viewFindViewById == null || viewFindViewById.getVisibility() != 0);
        if (expandableNotificationRow3 != null && z4 && z5) {
            NotificationEntry entry = expandableNotificationRow3.getEntry();
            if ((entry != null && (section = entry.getSection()) != null && Intrinsics.areEqual(section.getSectioner().getName(), MINIMIZED_SECTION_NAME) && entry.mRanking.isAmbient()) ? Intrinsics.areEqual(entry.getParent(), GroupEntry.ROOT_ENTRY) : false) {
                NotificationHeaderViewWrapper notificationHeaderViewWrapper22 = (NotificationHeaderViewWrapper) getBase();
                if (notificationHeaderViewWrapper22 == null || (expandButton3 = notificationHeaderViewWrapper22.getExpandButton()) == null) {
                    return;
                }
                if (this.expandButtonPaddingTop == 0 && expandButton3.getPaddingTop() != 0) {
                    this.expandButtonPaddingTop = expandButton3.getPaddingTop();
                }
                if (expandButton3.getPaddingTop() != 0) {
                    expandButton3.setPaddingRelative(expandButton3.getPaddingStart(), 0, expandButton3.getPaddingEnd(), expandButton3.getPaddingBottom());
                    return;
                }
                return;
            }
        }
        if (viewFindViewById != null) {
            if (viewFindViewById.getMeasuredHeight() == 0) {
                int layoutDirection = viewFindViewById.getContext().getResources().getConfiguration().getLayoutDirection();
                if (layoutDirection == 1 && viewFindViewById.getLayoutDirection() != layoutDirection) {
                    viewFindViewById.setLayoutDirection(layoutDirection);
                }
                viewFindViewById.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            measuredHeight = viewFindViewById.getMeasuredHeight();
        }
        if (z2 || measuredHeight != 0) {
            oplusNotificationHeaderViewWrapperExImp = this;
            oplusNotificationHeaderViewWrapperExImp.updateExpandButtonContainerParams(8388661, oplusNotificationHeaderViewWrapperExImp.expandButtonContainerMarginTop, oplusNotificationHeaderViewWrapperExImp.expandButtonPaddingTop, view10, z3);
        } else {
            oplusNotificationHeaderViewWrapperExImp = this;
            oplusNotificationHeaderViewWrapperExImp.updateExpandButtonContainerParams(8388629, 0, 0, view10, z3);
        }
        if (z3 || !z || (notificationHeaderViewWrapper2 = (NotificationHeaderViewWrapper) oplusNotificationHeaderViewWrapperExImp.getBase()) == null || (expandButton2 = notificationHeaderViewWrapper2.getExpandButton()) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = expandButton2.getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = -2;
            layoutParams = layoutParams4;
        }
        expandButton2.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateIconColor() {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.updateIconColor():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateIconContentDescription() {
        /*
            r4 = this;
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r4 = r4.getBase()
            com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper r4 = (com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper) r4
            if (r4 == 0) goto L7a
            com.android.internal.widget.CachingIconView r0 = r4.mIcon
            if (r0 != 0) goto Le
            goto L7a
        Le:
            android.view.View r0 = r4.mView
            r1 = 16908832(0x1020220, float:2.3878754E-38)
            android.view.View r0 = r0.findViewById(r1)
            if (r0 != 0) goto L1a
            goto L7a
        L1a:
            java.lang.CharSequence r1 = r0.getContentDescription()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L25
            goto L7a
        L25:
            android.widget.TextView r1 = r4.mAppNameText
            r2 = 0
            if (r1 == 0) goto L3a
            java.lang.CharSequence r1 = r1.getText()
            if (r1 == 0) goto L3a
            boolean r3 = android.text.TextUtils.isEmpty(r1)
            if (r3 != 0) goto L37
            goto L38
        L37:
            r1 = r2
        L38:
            if (r1 != 0) goto L5b
        L3a:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r1 = r4.mRow
            if (r1 == 0) goto L5a
            com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r1.getEntry()
            if (r1 == 0) goto L5a
            android.service.notification.StatusBarNotification r1 = r1.getSbn()
            if (r1 == 0) goto L5a
            android.app.Notification r1 = r1.getNotification()
            if (r1 == 0) goto L5a
            android.view.View r2 = r4.mView
            android.content.Context r2 = r2.getContext()
            java.lang.String r2 = r1.loadHeaderAppName(r2)
        L5a:
            r1 = r2
        L5b:
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 == 0) goto L62
            goto L7a
        L62:
            com.android.internal.widget.CachingIconView r2 = r4.mIcon
            java.lang.CharSequence r2 = r2.getContentDescription()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L73
            com.android.internal.widget.CachingIconView r4 = r4.mIcon
            r4.setContentDescription(r1)
        L73:
            r0.setContentDescription(r1)
            r4 = 1
            r0.setImportantForAccessibility(r4)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperExImp.updateIconContentDescription():void");
    }

    public final void updateIconRoundness(boolean z) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase();
        if (notificationHeaderViewWrapper != null) {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            boolean zIsFlavorTwoDeviceExpLessThanC = FlavorTwoFeatureOption.isFlavorTwoDeviceExpLessThanC();
            int i = zIsFlavorTwoDeviceExpLessThanC ? com.android.systemui.R.drawable.oplus_notification_small_icon_roundbg_circle : FlavorTwoFeatureOption.isFlavorTwoDeviceExp() ? com.android.systemui.R.drawable.oplus_notification_small_icon_roundbg_oneplus : com.android.systemui.R.drawable.oplus_notification_small_icon_roundbg;
            CachingIconView cachingIconView = notificationHeaderViewWrapper.mIcon;
            if (cachingIconView != null) {
                cachingIconView.setBackground(getContext().getDrawable(i));
            }
            CachingIconView cachingIconView2 = notificationHeaderViewWrapper.mIcon;
            if (cachingIconView2 != null) {
                cachingIconView2.setClipToOutline((zIsFlavorTwoDeviceExpLessThanC && z) ? false : true);
            }
            CachingIconView cachingIconView3 = notificationHeaderViewWrapper.mIcon;
            if (cachingIconView3 != null) {
                cachingIconView3.invalidateOutline();
            }
        }
    }

    public final void updateRecentlyAudiblyAlerted(ExpandableNotificationRow expandableNotificationRow) {
        NotificationHeaderViewWrapper notificationHeaderViewWrapper;
        long jCurrentTimeMillis = System.currentTimeMillis() - expandableNotificationRow.getEntry().getLastAudiblyAlertedMs();
        SourceType sourceType = ExpandableNotificationRow.BASE_VALUE;
        if (jCurrentTimeMillis >= 30000 || (notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) getBase()) == null) {
            return;
        }
        notificationHeaderViewWrapper.setRecentlyAudiblyAlerted(true);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void updateTextStyleForAlpha(TextView textView, float f, int i) {
        if (((NotificationHeaderViewWrapper) getBase()) != null) {
            if (textView != null && textView.getId() == 16909341) {
                textView.setTextColor(getContext().getResources().getColor(com.android.systemui.R.color.notification_primary_text_color));
            }
            updateTextStyleForAlpha(textView, i);
            if (textView != null) {
                textView.setTextSize(f);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.OplusNotificationHeaderViewWrapperEx
    public void updateTextStyleForAlpha(TextView textView, int i) {
        if (((NotificationHeaderViewWrapper) getBase()) == null || textView == null) {
            return;
        }
        textView.setTextColor(textView.getTextColors().withAlpha(i));
    }
}
