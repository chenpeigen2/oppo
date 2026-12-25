package com.android.systemui.mediaprojection.permission;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.media.projection.MediaProjectionConfig;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.R;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemCastPermissionDialogDelegate extends BaseMediaProjectionPermissionDialogDelegate {
    public static final Companion Companion = new Companion();
    private final Runnable onCancelClicked;
    private final Consumer<BaseMediaProjectionPermissionDialogDelegate> onStartRecordingClicked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.permission.SystemCastPermissionDialogDelegate$onCreate$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ SystemUIDialog $dialog;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SystemCastPermissionDialogDelegate this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.onStartRecordingClicked.accept(this.this$0);
                    this.$dialog.dismiss();
                    break;
                default:
                    this.this$0.onCancelClicked.run();
                    this.$dialog.dismiss();
                    break;
            }
        }
    }

    public SystemCastPermissionDialogDelegate(Context context, MediaProjectionConfig mediaProjectionConfig, Consumer<BaseMediaProjectionPermissionDialogDelegate> consumer, Runnable runnable, String str, boolean z, int i, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, SystemUIDialog.Factory factory) {
        Companion.getClass();
        MediaProjectionPermissionUtils mediaProjectionPermissionUtils = MediaProjectionPermissionUtils.INSTANCE;
        String singleAppDisabledText = mediaProjectionPermissionUtils.getSingleAppDisabledText(context, str, mediaProjectionConfig, z);
        DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ScreenShareOption(1, mediaProjectionPermissionUtils.getConnectedDisplays(displayManager).isEmpty() ? R.string.media_projection_entry_cast_permission_dialog_option_text_entire_screen : R.string.media_projection_entry_cast_permission_dialog_option_text_entire_screen_for_display, R.string.media_projection_entry_cast_permission_dialog_warning_entire_screen, R.string.media_projection_entry_cast_permission_dialog_continue_entire_screen, 0, 48, null, Build.MODEL));
        List list = listMutableListOf;
        List<Display> connectedDisplays = mediaProjectionPermissionUtils.getConnectedDisplays(displayManager);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(connectedDisplays, 10));
        for (Display display : connectedDisplays) {
            arrayList.add(new ScreenShareOption(2, R.string.media_projection_entry_cast_permission_dialog_option_text_entire_screen_for_display, R.string.media_projection_entry_app_permission_dialog_warning_entire_screen, R.string.media_projection_entry_app_permission_dialog_continue_entire_screen, display.getDisplayId(), 32, null, display.getName()));
        }
        CollectionsKt__MutableCollectionsKt.addAll(list, arrayList);
        ScreenShareOption screenShareOption = new ScreenShareOption(0, R.string.media_projection_entry_cast_permission_dialog_option_text_single_app, R.string.media_projection_entry_cast_permission_dialog_warning_single_app, R.string.media_projection_entry_generic_permission_dialog_continue_single_app, 0, 80, singleAppDisabledText, null);
        if (singleAppDisabledText != null) {
            listMutableListOf.add(screenShareOption);
        } else {
            listMutableListOf.add(0, screenShareOption);
        }
        super(context, CollectionsKt___CollectionsKt.toList(listMutableListOf), str, i, mediaProjectionMetricsLogger, Integer.valueOf(R.drawable.ic_cast_connected), factory);
        this.onStartRecordingClicked = consumer;
        this.onCancelClicked = runnable;
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        super.onCreate(systemUIDialog, bundle);
        setDialogTitle(R.string.media_projection_entry_cast_permission_dialog_title);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        setStartButtonOnClickListener(anonymousClass1);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        anonymousClass12.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        setCancelButtonOnClickListener(anonymousClass12);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.mediaprojection.permission.BaseMediaProjectionPermissionDialogDelegate, com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }
}
