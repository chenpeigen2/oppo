package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.android.systemui.plugins.qs.QSVolume;
import com.oplus.systemui.plugins.qs.OplusSeparateQSPluginImpl;
import com.oplus.systemui.plugins.qs.util.QSColorUtil;
import com.oplus.systemui.plugins.qs.util.QSThreadUtil;
import com.oplus.systemui.plugins.qs.widget.OneHandedEnableProvider;
import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;
import com.oplus.systemui.qs.base.seek.OplusQsVolumeSliderController;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableVolumeViewHolder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "EditableVolumeViewHolder";
    private final Context context;
    public boolean isBeingDragged;
    public boolean isEditMode;
    public boolean isListening;
    private final View.OnAttachStateChangeListener onAttachStateListener;
    private final Lazy qsVolume$delegate = LazyKt__LazyJVMKt.lazy(new EditableVolumeViewHolder$$ExternalSyntheticLambda0());
    private OplusQsToggleSliderLayout toggleSliderLayout;
    private final Lazy volumeSliderController$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableVolumeViewHolder$initSliderLayout$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements OneHandedEnableProvider {
        @Override // com.oplus.systemui.plugins.qs.widget.OneHandedEnableProvider
        public boolean getOneHandedEnable() {
            OplusSeparateQSPlugin.IStub proxy = OplusSeparateQSPluginImpl.Companion.getProxy();
            if (proxy != null) {
                return proxy.getOneHandedEnable();
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableVolumeViewHolder$onViewCreated$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class ViewOnClickListenerC21771 implements View.OnClickListener {
        public /* synthetic */ EditableVolumeViewHolder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.showVolumeDialog(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableVolumeViewHolder$onViewCreated$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements View.OnLongClickListener {
        public /* synthetic */ EditableVolumeViewHolder this$0;

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            this.this$0.showVolumeDialog(true);
            return true;
        }
    }

    /* renamed from: $r8$lambda$BM2j69Ta-D9gVpcmIoosqpHyWd0, reason: not valid java name */
    public static OplusQsVolumeSliderController m10391$r8$lambda$BM2j69TaD9gVpcmIoosqpHyWd0(EditableVolumeViewHolder editableVolumeViewHolder) {
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = editableVolumeViewHolder.toggleSliderLayout;
        QSVolume qsVolume = editableVolumeViewHolder.getQsVolume();
        Handler mainThreadHandler = editableVolumeViewHolder.context.getMainThreadHandler();
        Handler workHandler = QSThreadUtil.getWorkHandler();
        EditableVolumeViewHolder$create$1 editableVolumeViewHolder$create$1 = new EditableVolumeViewHolder$create$1();
        editableVolumeViewHolder$create$1.this$0 = editableVolumeViewHolder;
        VarHandle.storeStoreFence();
        return new OplusQsVolumeSliderController(oplusQsToggleSliderLayout, qsVolume, mainThreadHandler, workHandler, editableVolumeViewHolder$create$1);
    }

    public EditableVolumeViewHolder(Context context) {
        this.context = context;
        EditableVolumeViewHolder$$ExternalSyntheticLambda1 editableVolumeViewHolder$$ExternalSyntheticLambda1 = new EditableVolumeViewHolder$$ExternalSyntheticLambda1();
        editableVolumeViewHolder$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.volumeSliderController$delegate = LazyKt__LazyJVMKt.lazy(editableVolumeViewHolder$$ExternalSyntheticLambda1);
        EditableVolumeViewHolder$onAttachStateListener$1 editableVolumeViewHolder$onAttachStateListener$1 = new EditableVolumeViewHolder$onAttachStateListener$1();
        editableVolumeViewHolder$onAttachStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onAttachStateListener = editableVolumeViewHolder$onAttachStateListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QSVolume getQsVolume() {
        return (QSVolume) this.qsVolume$delegate.getValue();
    }

    private final OplusQsVolumeSliderController getVolumeSliderController() {
        return (OplusQsVolumeSliderController) this.volumeSliderController$delegate.getValue();
    }

    public final void initSliderLayout(OplusQsToggleSliderLayout oplusQsToggleSliderLayout) {
        this.toggleSliderLayout = oplusQsToggleSliderLayout;
        if (oplusQsToggleSliderLayout != null) {
            oplusQsToggleSliderLayout.setOneHandedEnableProvider(new AnonymousClass1());
        }
    }

    public final void onViewCreated() {
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = this.toggleSliderLayout;
        if (oplusQsToggleSliderLayout != null) {
            oplusQsToggleSliderLayout.addOnAttachStateChangeListener(this.onAttachStateListener);
        }
        getVolumeSliderController().init();
        OplusQsVolumeSliderController.updateSeekBarColor$default(getVolumeSliderController(), QsViewBackgroundKt.isMixColorSupport(this.context, QSColorUtil.isGaussBlurDisabled()), false, null, 6);
        OplusQsVolumeSliderController volumeSliderController = getVolumeSliderController();
        ViewOnClickListenerC21771 viewOnClickListenerC21771 = new ViewOnClickListenerC21771();
        viewOnClickListenerC21771.this$0 = this;
        VarHandle.storeStoreFence();
        volumeSliderController.setOnLayoutClickListener(viewOnClickListenerC21771);
        OplusQsVolumeSliderController volumeSliderController2 = getVolumeSliderController();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        volumeSliderController2.setLongClickListener(anonymousClass2);
    }

    public final void setBeingDragged(boolean z) {
        if (this.isBeingDragged != z) {
            this.isBeingDragged = z;
            OplusQsVolumeSliderController.updateSeekBarColor$default(getVolumeSliderController(), QsViewBackgroundKt.isMixColorSupport(this.context, QSColorUtil.isGaussBlurDisabled()), z, null, 4);
        }
    }

    public final void setEditMode(boolean z) {
        if (this.isEditMode != z) {
            this.isEditMode = z;
            getVolumeSliderController().setIsEditable(z);
        }
    }

    public final void setListening(boolean z) {
        if (this.isListening != z) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("[isListening] ", z), null, 8);
            this.isListening = z;
            getVolumeSliderController().setListening(z);
        }
    }

    public final void showVolumeDialog(boolean z) {
        OplusSeparateQSPlugin.IStub proxy;
        if (this.isListening && (proxy = OplusSeparateQSPluginImpl.Companion.getProxy()) != null) {
            proxy.showVolumeDialog(getQsVolume(), getVolumeSliderController(), z);
        }
    }

    public final void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "EditableVolumeViewHolder-->".concat("[updateColor] " + colorType));
        }
        getVolumeSliderController().updateColor(QsViewBackgroundKt.isMixColorSupport(this.context, QSColorUtil.isGaussBlurDisabled()), colorType);
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = this.toggleSliderLayout;
        if (oplusQsToggleSliderLayout != null) {
            oplusQsToggleSliderLayout.updateColor(QsViewBackgroundKt.isMixColorSupport(this.context, QSColorUtil.isGaussBlurDisabled()), this.isBeingDragged, colorType);
        }
    }
}
