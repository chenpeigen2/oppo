package com.oplus.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.TypedValue;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.ScalingDrawableWrapper;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.phone.OplusStatusIconStateSaver;
import com.android.systemui.statusbar.phone.StatusBarIconControllerEx;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.ui.IconManager;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.StatusBarIconList;
import com.oplus.systemui.notification.icon.SharedIconManager;
import com.oplus.systemui.statusbar.notification.util.OplusNotificationSmallIconUtil;
import com.oplus.systemui.statusbar.widget.StatIconView;
import com.oplus.systemui.utils.OplusContrastColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarIconControllerExImpl extends StatusBarIconControllerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "StatusBarIconControllerExImpl";
    private final CoroutineScope applicationScope;
    private final Lazy statusBarIconController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.StatusBarIconControllerExImpl$updateStatusBarIconDrawable$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ StatusBarIcon $icon;
        final /* synthetic */ StatusBarIconView $iconView;
        final /* synthetic */ StatusBarNotification $sbn;
        final /* synthetic */ boolean $withClear;
        int label;
        final /* synthetic */ StatusBarIconControllerExImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StatusBarNotification statusBarNotification, StatusBarIcon statusBarIcon, StatusBarIconView statusBarIconView, boolean z, StatusBarIconControllerExImpl statusBarIconControllerExImpl, Continuation continuation) {
            super(2, continuation);
            this.$sbn = statusBarNotification;
            this.$icon = statusBarIcon;
            this.$iconView = statusBarIconView;
            this.$withClear = z;
            this.this$0 = statusBarIconControllerExImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$sbn, this.$icon, this.$iconView, this.$withClear, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedIconManager sharedIconManager = (SharedIconManager) DependencyEx.sDependency.getDependency(SharedIconManager.class);
                StatusBarNotification statusBarNotification = this.$sbn;
                StatusBarIcon statusBarIcon = this.$icon;
                this.label = 1;
                obj = sharedIconManager.getSharedStatusBarIcon(statusBarNotification, statusBarIcon, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Drawable scalingDrawableWrapper = (Drawable) obj;
            StatusBarIcon statusBarIcon2 = this.$iconView.getStatusBarIcon();
            if (statusBarIcon2 == null) {
                return Unit.INSTANCE;
            }
            StatusBarIconView statusBarIconView = this.$iconView;
            Icon icon = statusBarIcon2.icon;
            Icon icon2 = this.$icon.icon;
            statusBarIconView.getClass();
            if (!StatusBarIconView.equalIcons(icon, icon2)) {
                return Unit.INSTANCE;
            }
            if (scalingDrawableWrapper != null) {
                StatusBarIconView statusBarIconView2 = this.$iconView;
                this.this$0.getClass();
                TypedValue typedValue = new TypedValue();
                statusBarIconView2.getResources().getValue(R.dimen.status_bar_icon_scale_factor, typedValue, true);
                float f = typedValue.getFloat();
                if (f != 1.0f) {
                    scalingDrawableWrapper = new ScalingDrawableWrapper(scalingDrawableWrapper, f);
                }
                statusBarIconView2.updateDrawable(scalingDrawableWrapper, this.$withClear);
                return Unit.INSTANCE;
            }
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, StatusBarIconControllerExImpl.TAG, "shared statusBar icon unavailable, key=" + this.$sbn.getKey() + ", type=" + this.$icon.type + ", pkg=" + this.$sbn.getPackageName(), null, 8);
            this.$iconView.updateDrawable(null, this.$withClear);
            return Unit.INSTANCE;
        }
    }

    public StatusBarIconControllerExImpl(Lazy lazy, CoroutineScope coroutineScope) {
        this.statusBarIconController = lazy;
        this.applicationScope = coroutineScope;
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public OplusStatusIconStateSaver createIconStateSaver() {
        return new OplusStatusIconStateSaverImpl();
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public StatusBarIconView onCreateStatusBarIconView(Context context, String str, boolean z) {
        return new StatIconView(context, str, z);
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public void restoreIconInstanceState(List<? extends IconManager> list, Bundle bundle) {
        OplusStatusIconStateSaver iconStateSaver;
        for (IconManager iconManager : list) {
            Bundle bundle2 = bundle.getBundle(iconManager.getTag());
            if (bundle2 != null && (iconStateSaver = iconManager.getIconStateSaver()) != null) {
                for (int i = 0; i < iconManager.mGroup.getChildCount(); i++) {
                    iconStateSaver.onRestoreIconInstanceState((StatusIconDisplayable) iconManager.mGroup.getChildAt(i), bundle2);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public Bundle saveIconInstanceState(List<? extends IconManager> list) {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        for (IconManager iconManager : list) {
            OplusStatusIconStateSaver iconStateSaver = iconManager.getIconStateSaver();
            if (iconStateSaver == null) {
                bundle = null;
            } else {
                Bundle bundle3 = new Bundle();
                for (int i = 0; i < iconManager.mGroup.getChildCount(); i++) {
                    iconStateSaver.onSaveIconInstanceState((StatusIconDisplayable) iconManager.mGroup.getChildAt(i), bundle3);
                }
                bundle = bundle3;
            }
            if (bundle != null) {
                bundle2.putBundle(iconManager.getTag(), bundle);
            }
        }
        return bundle2;
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public void setIcon(Context context, String str, int i, int i2, CharSequence charSequence, StatusBarIconList statusBarIconList) {
        StatusBarIconHolder iconHolder = statusBarIconList.getIconHolder(0, str);
        if (iconHolder == null) {
            OplusStatusBarIcon oplusStatusBarIcon = new OplusStatusBarIcon(UserHandle.SYSTEM, context.getPackageName(), Icon.createWithResource(context, i), 0, 0, charSequence, StatusBarIcon.Type.SystemIcon);
            oplusStatusBarIcon.setForeDrawableResId(i2);
            ((StatusBarIconControllerImpl) ((StatusBarIconController) this.statusBarIconController.get())).setIcon(str, StatusBarIconHolder.Companion.fromIcon(oplusStatusBarIcon));
        } else {
            StatusBarIcon icon = iconHolder.getIcon();
            OplusStatusBarIcon oplusStatusBarIcon2 = icon instanceof OplusStatusBarIcon ? (OplusStatusBarIcon) icon : null;
            if (oplusStatusBarIcon2 != null) {
                oplusStatusBarIcon2.setForeDrawableResId(i2);
            }
            ((StatusBarIconControllerImpl) ((StatusBarIconController) this.statusBarIconController.get())).setIcon(str, i, charSequence);
        }
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public boolean updateStatusBarIconDrawable(StatusBarIconView statusBarIconView, StatusBarNotification statusBarNotification, StatusBarIcon statusBarIcon, boolean z) {
        if (statusBarNotification == null || statusBarIcon.preloadedIcon != null) {
            return false;
        }
        StatusBarIcon.Type type = statusBarIcon.type;
        if (type != StatusBarIcon.Type.NotifSmallIcon && type != StatusBarIcon.Type.PeopleAvatar) {
            return false;
        }
        BuildersKt.launch$default(this.applicationScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(statusBarNotification, statusBarIcon, statusBarIconView, z, this, null), 2);
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.StatusBarIconControllerEx
    public void updateStatusBarIconGrayScale(Drawable drawable, StatusBarIconView statusBarIconView, StatusBarNotification statusBarNotification) {
        if (statusBarNotification != null) {
            statusBarIconView.getTag(R.id.icon_is_grayscale);
            boolean z = !OplusNotificationSmallIconUtil.useAppIconForSmallIcon(statusBarNotification.getNotification()) && OplusContrastColorUtil.getInstance(statusBarIconView.getContext().getApplicationContext()).isGrayscaleIcon(drawable);
            statusBarIconView.setTag(R.id.icon_is_grayscale, Boolean.valueOf(z));
            statusBarIconView.setIsIconColorable(z);
        }
    }
}
