package com.android.systemui.volume;

import android.R;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.plugins.VolumeDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CsdWarningDialogDelegate implements SystemUIDialog.Delegate, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, DialogInterface.OnClickListener {
    public static final String TAG = Util.logTag(CsdWarningDialogDelegate.class);
    public final Optional mActionIntents;
    public final AudioManager mAudioManager;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public int mCachedMediaStreamVolume;
    public final Context mContext;
    public final int mCsdWarning;
    public final DelayableExecutor mDelayableExecutor;
    public final CsdWarningDialogDelegate$$ExternalSyntheticLambda0 mNoUserActionRunnable;
    public final NotificationManager mNotificationManager;
    public final Runnable mOnCleanup;
    public final AnonymousClass1 mReceiver;
    public final BroadcastReceiver mReceiverDismissNotification;
    public final BroadcastReceiver mReceiverUndo;
    public long mShowTime;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;
    public final Object mTimerLock = new Object();
    public ExecutorImpl.ExecutionToken mCancelScheduledNoUserActionRunnable = null;
    public final Set mDialogs = new HashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CsdWarningDialogDelegate create(int i, Runnable runnable, Optional optional);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.BroadcastReceiver, com.android.systemui.volume.CsdWarningDialogDelegate$1] */
    public CsdWarningDialogDelegate(int i, Context context, AudioManager audioManager, NotificationManager notificationManager, DelayableExecutor delayableExecutor, Runnable runnable, Optional optional, BroadcastDispatcher broadcastDispatcher, SystemUIDialog.Factory factory) {
        final int i2 = 0;
        ?? r1 = new BroadcastReceiver(this) { // from class: com.android.systemui.volume.CsdWarningDialogDelegate.1
            public final /* synthetic */ CsdWarningDialogDelegate this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i2) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received ACTION_CLOSE_SYSTEM_DIALOGS");
                            }
                            this.this$0.mDialogs.forEach(new CsdWarningDialogDelegate$1$$ExternalSyntheticLambda0());
                            this.this$0.mDialogs.clear();
                            Runnable runnable2 = this.this$0.mOnCleanup;
                            if (runnable2 != null) {
                                runnable2.run();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (VolumeDialog.ACTION_VOLUME_UNDO.equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received ACTION_VOLUME_UNDO");
                            }
                            CsdWarningDialogDelegate csdWarningDialogDelegate = this.this$0;
                            csdWarningDialogDelegate.mAudioManager.setStreamVolume(3, csdWarningDialogDelegate.mCachedMediaStreamVolume, 1);
                            this.this$0.mNotificationManager.cancel(1007);
                            this.this$0.destroy();
                            break;
                        }
                        break;
                    default:
                        if ("com.android.systemui.volume.DISMISS_CSD_NOTIFICATION".equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received DISMISS_CSD_NOTIFICATION");
                            }
                            this.this$0.destroy();
                            break;
                        }
                        break;
                }
            }
        };
        this.mReceiver = r1;
        final int i3 = 1;
        this.mReceiverUndo = new BroadcastReceiver(this) { // from class: com.android.systemui.volume.CsdWarningDialogDelegate.1
            public final /* synthetic */ CsdWarningDialogDelegate this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i3) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received ACTION_CLOSE_SYSTEM_DIALOGS");
                            }
                            this.this$0.mDialogs.forEach(new CsdWarningDialogDelegate$1$$ExternalSyntheticLambda0());
                            this.this$0.mDialogs.clear();
                            Runnable runnable2 = this.this$0.mOnCleanup;
                            if (runnable2 != null) {
                                runnable2.run();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (VolumeDialog.ACTION_VOLUME_UNDO.equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received ACTION_VOLUME_UNDO");
                            }
                            CsdWarningDialogDelegate csdWarningDialogDelegate = this.this$0;
                            csdWarningDialogDelegate.mAudioManager.setStreamVolume(3, csdWarningDialogDelegate.mCachedMediaStreamVolume, 1);
                            this.this$0.mNotificationManager.cancel(1007);
                            this.this$0.destroy();
                            break;
                        }
                        break;
                    default:
                        if ("com.android.systemui.volume.DISMISS_CSD_NOTIFICATION".equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received DISMISS_CSD_NOTIFICATION");
                            }
                            this.this$0.destroy();
                            break;
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        this.mReceiverDismissNotification = new BroadcastReceiver(this) { // from class: com.android.systemui.volume.CsdWarningDialogDelegate.1
            public final /* synthetic */ CsdWarningDialogDelegate this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i4) {
                    case 0:
                        if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received ACTION_CLOSE_SYSTEM_DIALOGS");
                            }
                            this.this$0.mDialogs.forEach(new CsdWarningDialogDelegate$1$$ExternalSyntheticLambda0());
                            this.this$0.mDialogs.clear();
                            Runnable runnable2 = this.this$0.mOnCleanup;
                            if (runnable2 != null) {
                                runnable2.run();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (VolumeDialog.ACTION_VOLUME_UNDO.equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received ACTION_VOLUME_UNDO");
                            }
                            CsdWarningDialogDelegate csdWarningDialogDelegate = this.this$0;
                            csdWarningDialogDelegate.mAudioManager.setStreamVolume(3, csdWarningDialogDelegate.mCachedMediaStreamVolume, 1);
                            this.this$0.mNotificationManager.cancel(1007);
                            this.this$0.destroy();
                            break;
                        }
                        break;
                    default:
                        if ("com.android.systemui.volume.DISMISS_CSD_NOTIFICATION".equals(intent.getAction())) {
                            if (D.BUG) {
                                Log.d(CsdWarningDialogDelegate.TAG, "Received DISMISS_CSD_NOTIFICATION");
                            }
                            this.this$0.destroy();
                            break;
                        }
                        break;
                }
            }
        };
        this.mCsdWarning = i;
        this.mContext = context;
        this.mAudioManager = audioManager;
        this.mNotificationManager = notificationManager;
        this.mOnCleanup = runnable;
        this.mDelayableExecutor = delayableExecutor;
        this.mActionIntents = optional;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mSystemUIDialogFactory = factory;
        context.registerReceiver(r1, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), 2);
        if (i != 1) {
            this.mNoUserActionRunnable = null;
            return;
        }
        CsdWarningDialogDelegate$$ExternalSyntheticLambda0 csdWarningDialogDelegate$$ExternalSyntheticLambda0 = new CsdWarningDialogDelegate$$ExternalSyntheticLambda0();
        csdWarningDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mNoUserActionRunnable = csdWarningDialogDelegate$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog.Factory factory = this.mSystemUIDialogFactory;
        SystemUIDialog systemUIDialogCreate = factory.create(factory.mContext, this);
        systemUIDialogCreate.getWindow().setType(2010);
        systemUIDialogCreate.setShowForAllUsers(true);
        Context context = this.mContext;
        int i = this.mCsdWarning;
        int i2 = R.string.ext_media_missing_title;
        if (i != 1) {
            if (i != 3) {
                Log.e(TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid CSD warning event "), new Exception());
            } else {
                i2 = R.string.ext_media_move_failure_message;
            }
        }
        systemUIDialogCreate.setMessage(context.getString(i2));
        systemUIDialogCreate.setButton(-1, this.mContext.getString(com.android.systemui.R.string.csd_button_keep_listening), this);
        systemUIDialogCreate.setButton(-2, this.mContext.getString(com.android.systemui.R.string.csd_button_lower_volume), this);
        systemUIDialogCreate.setOnDismissListener(this);
        this.mDialogs.add(systemUIDialogCreate);
        return systemUIDialogCreate;
    }

    public void destroy() {
        if (!this.mActionIntents.isPresent() || ((List) this.mActionIntents.get()).isEmpty()) {
            return;
        }
        this.mBroadcastDispatcher.unregisterReceiver(this.mReceiverUndo);
        this.mBroadcastDispatcher.unregisterReceiver(this.mReceiverDismissNotification);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            Fragment$5$$ExternalSyntheticOutline0.m(this.mCsdWarning, TAG, new StringBuilder("Lower volume pressed for CSD warning "));
            this.mAudioManager.lowerVolumeToRs1();
            dialogInterface.dismiss();
        }
        if (D.BUG) {
            ExifInterface$$ExternalSyntheticOutline1.m(i, "on click ", TAG);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
        super.onCreate(dialog, bundle);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.mDialogs.remove(dialogInterface);
        try {
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Error unregistering broadcast receiver", e);
        }
        Runnable runnable = this.mOnCleanup;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 24) {
            return true;
        }
        if (i != 25 || System.currentTimeMillis() - this.mShowTime <= 1000) {
            return false;
        }
        Log.i(TAG, "Confirmed CSD exposure warning via VOLUME_DOWN");
        dialogInterface.dismiss();
        return false;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStart(Dialog dialog) {
        this.mShowTime = System.currentTimeMillis();
        synchronized (this.mTimerLock) {
            try {
                CsdWarningDialogDelegate$$ExternalSyntheticLambda0 csdWarningDialogDelegate$$ExternalSyntheticLambda0 = this.mNoUserActionRunnable;
                if (csdWarningDialogDelegate$$ExternalSyntheticLambda0 != null) {
                    this.mCancelScheduledNoUserActionRunnable = this.mDelayableExecutor.executeDelayed(csdWarningDialogDelegate$$ExternalSyntheticLambda0, 5000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        synchronized (this.mTimerLock) {
            try {
                ExecutorImpl.ExecutionToken executionToken = this.mCancelScheduledNoUserActionRunnable;
                if (executionToken != null) {
                    executionToken.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }
}
