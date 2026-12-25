package com.android.wm.shell.back;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Slog;
import android.window.BackNavigationInfo;
import android.window.TransitionInfo;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.OplusPanoramaWorkBranchAnimController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BackAnimationControllerExt {
    private static final int MESSAGE_BACK_INVOKED = 1;
    private static final String TAG = "BackAnimationControllerExt";
    private static BackAnimationControllerExt mInstance;
    private Messenger mBackInvokedMessenger;
    private Context mContext;
    private BackInvokedProviderStateListener mListener = new AnonymousClass1();
    private ShellExecutor mShellExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.back.BackAnimationControllerExt$1, reason: invalid class name */
    class AnonymousClass1 implements BackInvokedProviderStateListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBackInvokedMessengerUpdated$0(Messenger messenger) {
            BackAnimationControllerExt.this.mBackInvokedMessenger = messenger;
            Slog.d(BackAnimationControllerExt.TAG, "onBackInvokedMessengerUpdated, " + messenger);
        }

        @Override // com.android.wm.shell.back.BackAnimationControllerExt.BackInvokedProviderStateListener
        public void onBackInvokedMessengerUpdated(Messenger messenger) {
            ShellExecutor shellExecutor = BackAnimationControllerExt.this.mShellExecutor;
            BackAnimationControllerExt$1$$ExternalSyntheticLambda0 backAnimationControllerExt$1$$ExternalSyntheticLambda0 = new BackAnimationControllerExt$1$$ExternalSyntheticLambda0();
            backAnimationControllerExt$1$$ExternalSyntheticLambda0.f$0 = this;
            backAnimationControllerExt$1$$ExternalSyntheticLambda0.f$1 = messenger;
            VarHandle.storeStoreFence();
            shellExecutor.execute(backAnimationControllerExt$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BackInvokedProvider extends ContentProvider {
        public static final String AUTHORITY_BACK_INVOKED = "com.oplus.shell.BackInvokedProvider";
        private static final String BACK_INVOKED_MESSENGER = "backInvokedMessenger";
        public static final String METHOD_INIT_BACK_INVOKED_PROVIDER = "initBackInvokedProvider";
        public static final String METHOD_UPDATE_BACK_INVOKED_MESSENGER = "updateBackInvokedMessenger";
        private static BackInvokedProvider sInstance;
        private BackInvokedProviderStateListener mListener;

        public static BackInvokedProvider getInstance() {
            return sInstance;
        }

        private void onBackInvokedMessengerUpdated(Bundle bundle) {
            if (this.mListener == null) {
                initListener();
            }
            BackInvokedProviderStateListener backInvokedProviderStateListener = this.mListener;
            if (backInvokedProviderStateListener == null || bundle == null) {
                return;
            }
            backInvokedProviderStateListener.onBackInvokedMessengerUpdated((Messenger) bundle.getParcelable(BACK_INVOKED_MESSENGER));
        }

        @Override // android.content.ContentProvider
        public Bundle call(String str, String str2, String str3, Bundle bundle) {
            if (getContext().checkCallingPermission("com.oplus.permission.BACK_INVOKE_PROVIDER") != 0) {
                Slog.d(BackAnimationControllerExt.TAG, "BackInvokedProvider return null");
                return null;
            }
            if (AUTHORITY_BACK_INVOKED.equals(str)) {
                if (METHOD_UPDATE_BACK_INVOKED_MESSENGER.equals(str2)) {
                    onBackInvokedMessengerUpdated(bundle);
                } else if (METHOD_INIT_BACK_INVOKED_PROVIDER.equals(str2)) {
                    initListener();
                }
            }
            return super.call(str, str2, str3, bundle);
        }

        @Override // android.content.ContentProvider
        public int delete(Uri uri, String str, String[] strArr) {
            return 0;
        }

        @Override // android.content.ContentProvider
        public String getType(Uri uri) {
            return null;
        }

        public void initListener() {
            if (BackAnimationControllerExt.getInstance() != null) {
                setBackInvokedProviderStateListener(BackAnimationControllerExt.getInstance().mListener);
                Slog.d(BackAnimationControllerExt.TAG, "BackInvokedProvider initListener");
            }
        }

        @Override // android.content.ContentProvider
        public Uri insert(Uri uri, ContentValues contentValues) {
            return null;
        }

        @Override // android.content.ContentProvider
        public boolean onCreate() {
            sInstance = this;
            return false;
        }

        @Override // android.content.ContentProvider
        public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            return null;
        }

        public void setBackInvokedProviderStateListener(BackInvokedProviderStateListener backInvokedProviderStateListener) {
            this.mListener = backInvokedProviderStateListener;
        }

        @Override // android.content.ContentProvider
        public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface BackInvokedProviderStateListener {
        void onBackInvokedMessengerUpdated(Messenger messenger);
    }

    public BackAnimationControllerExt(Context context, ShellExecutor shellExecutor) {
        mInstance = this;
        this.mContext = context;
        this.mShellExecutor = shellExecutor;
    }

    public static BackAnimationControllerExt getInstance() {
        return mInstance;
    }

    private boolean isSameChange(ComponentName componentName, ComponentName componentName2) {
        return (componentName == null || componentName2 == null || componentName.getClassName() == null || componentName2.getClassName() == null || !componentName.getClassName().equals(componentName2.getClassName())) ? false : true;
    }

    public void dispatchOnBackInvoked() {
        try {
            Messenger messenger = this.mBackInvokedMessenger;
            if (messenger != null) {
                messenger.send(new Message().setWhat(1));
            }
        } catch (RemoteException e) {
            Slog.d(TAG, "dispatchOnBackInvoked catch exception: " + e.getMessage());
        }
    }

    public boolean isTabletPanoramaWorkEnable() {
        return OplusPanoramaWorkBranchAnimController.isTabletPanoramaWorkEnable();
    }

    public boolean shouldMergeForCloseTransition(TransitionInfo transitionInfo, TransitionInfo transitionInfo2, BackNavigationInfo backNavigationInfo) {
        if (backNavigationInfo != null && ((backNavigationInfo.getType() == 2 || backNavigationInfo.getType() == 3) && transitionInfo != null && transitionInfo2 != null && transitionInfo.getType() == 13 && transitionInfo2.getType() == 2 && transitionInfo.getTrack() == transitionInfo2.getTrack() && transitionInfo.getChanges().size() == 2 && transitionInfo2.getChanges().size() == 2)) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < 2; i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo2.getChanges().get(i);
                if (change == null || change2 == null || !change.hasFlags(13) || !change2.hasFlags(13)) {
                    return false;
                }
                if (change.getMode() == 6 && change2.getMode() == 2 && isSameChange(change.getActivityComponent(), change2.getActivityComponent())) {
                    z = true;
                }
                if (change.getMode() == 3 && change2.getMode() == 3 && isSameChange(change.getActivityComponent(), change2.getActivityComponent())) {
                    z2 = true;
                }
            }
            if (z && z2) {
                Slog.d(TAG, "ShellBackPreview: shouldMergeForCloseTransition，readyInfoID=" + transitionInfo2.getDebugId());
                return true;
            }
        }
        return false;
    }
}
