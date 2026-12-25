package com.oplus.flashbacksdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.oplus.flashbacksdk.IViewsService;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashViewsManager {
    private static final int BITMAP_MAX_BYTE_COUNT = 3145728;
    public static final int BITMAP_MAX_HEIGHT = 500;
    public static final int BITMAP_MAX_WIDTH = 650;
    public static final int EVENT_ALL = 3;
    public static final int EVENT_CLICK = 1;
    public static final int EVENT_LONG_CLICK = 2;
    public static final int EVENT_NONE = 0;
    public static final String KEY_FLASHVIEWS = "FlashViews";
    public static final String KEY_VIEWACTION = "ViewAction";
    public static final int MAX_CONTENT_LENGTH = 32;
    private static final int MAX_TASK_COUNT = 999;
    public static final int MAX_TITLE_LENGTH = 16;
    private static final String TAG = "FlashViews";
    private static int mId;
    private boolean mAutoReconnect;
    private final Context mContext;
    private final FlashViews mFlashViews;
    private final FlashViewsManager$mFlashViewsConnection$1 mFlashViewsConnection;
    private volatile boolean mHasDestroyed;
    private volatile boolean mInitState;
    private volatile boolean mIsBind;
    private ResultCallback mResultCallback;
    private final IBinder.DeathRecipient mServiceDeathRecipient;
    private final Object mTaskLock;
    private final LinkedList<Function0> mTaskQueue;
    private final boolean mUseAppIcon;
    private final Object mViewEventLock;
    private final HashMap<Integer, Companion.ViewEvent> mViewEvents;
    private IViewsService mViewServices;
    private final FlashViewsManager$mViewsSession$1 mViewsSession;
    public static final Companion Companion = new Companion(null);
    private static final Handler mUiHandler = new Handler(Looper.getMainLooper());
    private static final Lazy FEATURE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager$Companion$FEATURE$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("Zmxhc2hfdmlld3NfZm9yX2FpcnZpZXdfZW5hYmxl", 0), StandardCharsets.UTF_8);
        }
    });
    private static final Lazy SETTINGS_FLASH_VIEWS_ENABLE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager$Companion$SETTINGS_FLASH_VIEWS_ENABLE$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("YWlyX3ZpZXdfdG9nZ2xl", 0), StandardCharsets.UTF_8);
        }
    });
    private static final Lazy AOD_FEATURE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager$Companion$AOD_FEATURE$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("U2V0dGluZ19Bb2RFbmFibGU=", 0), StandardCharsets.UTF_8);
        }
    });
    private static final Lazy AOD_SCENE_FEATURE$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager$Companion$AOD_SCENE_FEATURE$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new String(Base64.decode("U2V0dGluZ19Bb2RTY2VuZUluZm9Td2l0Y2hFbmFibGU", 0), StandardCharsets.UTF_8);
        }
    });

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ResultCallback {
        void onCreated();

        void onDestroyed();
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [com.oplus.flashbacksdk.FlashViewsManager$mFlashViewsConnection$1] */
    private FlashViewsManager(Context context, FlashViews flashViews, boolean z, ResultCallback resultCallback) {
        this.mContext = context;
        this.mFlashViews = flashViews;
        this.mUseAppIcon = z;
        this.mResultCallback = resultCallback;
        this.mViewEventLock = new Object();
        this.mTaskLock = new Object();
        this.mTaskQueue = new LinkedList<>();
        this.mViewEvents = new HashMap<>();
        this.mServiceDeathRecipient = new IBinder.DeathRecipient() { // from class: com.oplus.flashbacksdk.FlashViewsManager$mServiceDeathRecipient$1
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                this.this$0.mIsBind = false;
                Log.i("FlashViews", "onBinderDied.");
                if (this.this$0.mAutoReconnect) {
                    this.this$0.mAutoReconnect = false;
                    this.this$0.recreate();
                }
                synchronized (this.this$0.mTaskLock) {
                    this.this$0.mTaskLock.notify();
                }
            }
        };
        this.mViewsSession = new FlashViewsManager$mViewsSession$1(this);
        this.mFlashViewsConnection = new ServiceConnection() { // from class: com.oplus.flashbacksdk.FlashViewsManager$mFlashViewsConnection$1
            @Override // android.content.ServiceConnection
            public void onBindingDied(ComponentName componentName) {
                super.onBindingDied(componentName);
                this.this$0.mIsBind = false;
                this.this$0.mViewServices = null;
                Log.d("FlashViews", "onBindingDied");
                boolean z2 = this.this$0.mAutoReconnect;
                FlashViewsManager flashViewsManager = this.this$0;
                if (z2) {
                    flashViewsManager.recreate();
                } else {
                    flashViewsManager.mViewsSession.unlinkToDeath(this.this$0.mServiceDeathRecipient, 0);
                }
            }

            @Override // android.content.ServiceConnection
            public void onNullBinding(ComponentName componentName) {
                super.onNullBinding(componentName);
                Log.d("FlashViews", "onNullBinding");
                FlashViewsManager flashViewsManager = this.this$0;
                flashViewsManager.unbindService(flashViewsManager.mContext, true);
                this.this$0.mResultCallback.onDestroyed();
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder == null) {
                    Log.e("FlashViews", "FlashViewsService connect failed for null binder. Contact the FlashBack SDK developer for more detail.");
                    return;
                }
                Log.d("FlashViews", "onServiceConnected");
                FlashViewsManager flashViewsManager = this.this$0;
                IViewsService iViewsServiceAsInterface = IViewsService.Stub.asInterface(iBinder);
                if (iViewsServiceAsInterface == null) {
                    ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type com.oplus.flashbacksdk.IViewsService");
                    return;
                }
                flashViewsManager.mViewServices = iViewsServiceAsInterface;
                Bundle bundle = new Bundle();
                bundle.setClassLoader(FlashViews.class.getClassLoader());
                bundle.putParcelable("FlashViews", this.this$0.mFlashViews);
                IViewsService iViewsService = this.this$0.mViewServices;
                iViewsService.getClass();
                iViewsService.addViews(this.this$0.mViewsSession, bundle);
                this.this$0.mIsBind = true;
                this.this$0.mViewsSession.linkToDeath(this.this$0.mServiceDeathRecipient, 0);
                boolean z2 = this.this$0.mUseAppIcon;
                FlashViewsManager flashViewsManager2 = this.this$0;
                if (z2) {
                    flashViewsManager2.setAppIcon();
                } else {
                    synchronized (flashViewsManager2.mTaskLock) {
                        this.this$0.mTaskLock.notify();
                    }
                }
                this.this$0.mResultCallback.onCreated();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                Log.d("FlashViews", "onServiceDisconnected");
                this.this$0.mIsBind = false;
                this.this$0.mViewServices = null;
                boolean z2 = this.this$0.mAutoReconnect;
                FlashViewsManager flashViewsManager = this.this$0;
                if (z2) {
                    flashViewsManager.recreate();
                } else {
                    flashViewsManager.mViewsSession.unlinkToDeath(this.this$0.mServiceDeathRecipient, 0);
                }
                synchronized (this.this$0.mTaskLock) {
                    this.this$0.mTaskLock.notify();
                }
            }
        };
        this.mInitState = true;
        doTask();
        recreate();
    }

    private final void addViewAction(final Companion.ViewAction viewAction) {
        if (this.mInitState) {
            invokeAfterBind(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager.addViewAction.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putParcelable(FlashViewsManager.KEY_VIEWACTION, viewAction);
                        IViewsService iViewsService = FlashViewsManager.this.mViewServices;
                        if (iViewsService == null) {
                            return Integer.valueOf(Log.e("FlashViews", "wtf, service already bind but is a null bind?"));
                        }
                        iViewsService.applyViewAction(FlashViewsManager.this.mViewsSession, bundle);
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        return Integer.valueOf(Log.e("FlashViews", "addViewAction failed for: " + e));
                    }
                }
            });
        }
    }

    private final void bindService(Context context, Intent intent) {
        if (this.mIsBind) {
            return;
        }
        try {
            context.bindService(intent, this.mFlashViewsConnection, 1);
        } catch (Throwable th) {
            Log.e("FlashViews", "Service bind failed: " + th);
        }
    }

    public static final boolean checkBitmapSize(Bitmap bitmap) {
        return Companion.checkBitmapSize(bitmap);
    }

    private final void connectService() {
        if (this.mIsBind) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage(ViewsConfiguration.getSERVICE_PKG());
        intent.setAction(ViewsConfiguration.getSERVICE_ACTION());
        intent.setComponent(new ComponentName(ViewsConfiguration.getSERVICE_PKG(), ViewsConfiguration.getSERVICE_COMPONENT_NAME()));
        intent.putExtra("appName", this.mContext.getPackageName());
        intent.putExtra("appVersionName", this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).versionName);
        intent.putExtra("appVersionCode", String.valueOf(this.mContext.getPackageManager().getPackageInfo(this.mContext.getPackageName(), 0).getLongVersionCode()));
        bindService(this.mContext, intent);
    }

    public static final String convertToName(int i) {
        return Companion.convertToName(i);
    }

    public static final Class<?> convertToView(int i) {
        return Companion.convertToView(i);
    }

    private final void destroyInner() {
        if (this.mInitState) {
            if (this.mIsBind) {
                try {
                    IViewsService iViewsService = this.mViewServices;
                    if (iViewsService != null) {
                        iViewsService.destroy(this.mViewsSession);
                    }
                } catch (Exception e) {
                    IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("destroy mViewsSession exception: "), "FlashViews");
                }
            }
            unbindService$default(this, this.mContext, false, 2, null);
        }
    }

    private final void doTask() {
        mId = (mId + 1) % 16;
        new Thread(new Runnable() { // from class: com.oplus.flashbacksdk.FlashViewsManager.doTask.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (FlashViewsManager.this.mTaskLock) {
                    while (FlashViewsManager.this.mInitState) {
                        FlashViewsManager.this.mTaskLock.wait();
                        if (FlashViewsManager.this.mIsBind) {
                            Iterator it = FlashViewsManager.this.mTaskQueue.iterator();
                            while (it.hasNext()) {
                                ((Function0) it.next()).invoke();
                                it.remove();
                            }
                        }
                    }
                }
            }
        }, "FlashViewSdk@" + mId).start();
    }

    private final Bitmap drawableToBitmap(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    private final void invokeAfterBind(Function0 function0) {
        synchronized (this.mTaskLock) {
            if (!this.mIsBind && this.mTaskQueue.size() >= 999) {
                Log.w("FlashViews", "too much view actions waiting to be executed, ignore!");
            } else {
                this.mTaskQueue.add(function0);
                this.mTaskLock.notify();
            }
        }
    }

    public static final boolean isAodSupport(Context context) {
        return Companion.isAodSupport(context);
    }

    public static final boolean isAppToggleOn(Context context) {
        return Companion.isAppToggleOn(context);
    }

    public static final boolean isSupportFlashViews(Context context) {
        return Companion.isSupportFlashViews(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recreate() {
        if (this.mInitState) {
            connectService();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAppIcon() {
        setSmallImage(drawableToBitmap(this.mContext.getApplicationInfo().loadIcon(this.mContext.getPackageManager())));
    }

    private final FlashViewsManager setImageViewRes(int i, Bitmap bitmap) {
        if (this.mInitState) {
            addViewAction(new BitmapResAction(i, bitmap));
            return this;
        }
        Log.w("FlashViews", "service is not init, setImageViewRes(" + Companion.convertToName(i) + ") failed!");
        return this;
    }

    private final FlashViewsManager setTextColor(int i, int i2) {
        if (this.mInitState) {
            addViewAction(new TextColorAction(i, i2));
            return this;
        }
        StringBuilder sb = new StringBuilder("service is not init, setTextColor(");
        sb.append(Companion.convertToName(i));
        sb.append(", ");
        sb.append(i2);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
        return this;
    }

    private final FlashViewsManager setTextSize(int i, int i2, float f) {
        if (this.mInitState) {
            addViewAction(new TextSizeAction(i, i2, f));
            return this;
        }
        Log.w("FlashViews", "service is not init, setTextSize(" + Companion.convertToName(i) + ", " + i2 + ", " + f + ") failed!");
        return this;
    }

    private final FlashViewsManager setTextViewText(int i, String str) {
        if (this.mInitState) {
            addViewAction(new TextAction(i, str));
            return this;
        }
        StringBuilder sb = new StringBuilder("service is not init, setTextViewText(");
        sb.append(Companion.convertToName(i));
        sb.append(", ");
        sb.append(str);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
        return this;
    }

    private final FlashViewsManager setViewOnClick(int i, IViewClickListener iViewClickListener) {
        if (this.mInitState) {
            synchronized (this.mViewEventLock) {
                this.mViewEvents.put(Integer.valueOf(i), new Companion.ViewEvent(1, iViewClickListener));
            }
            addViewAction(new OnClickAction(i, 1));
            return this;
        }
        Log.w("FlashViews", "service is not init, setViewOnClick(" + Companion.convertToName(i) + ") failed!");
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unbindService(Context context, boolean z) {
        this.mHasDestroyed = true;
        if (this.mIsBind || z) {
            this.mIsBind = false;
            this.mInitState = false;
            try {
                Log.d("FlashViews", "unbindService");
                context.unbindService(this.mFlashViewsConnection);
            } catch (Throwable th) {
                Log.e("FlashViews", "unbindService failed: " + th);
            }
            synchronized (this.mTaskLock) {
                this.mTaskLock.notify();
            }
        }
    }

    public static /* synthetic */ void unbindService$default(FlashViewsManager flashViewsManager, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        flashViewsManager.unbindService(context, z);
    }

    public final void destroy() {
        destroyInner();
    }

    public final int getVersion() {
        try {
            return Integer.parseInt(BuildConfig.SDK_VERSION);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final boolean hasDestroyed() {
        return this.mHasDestroyed;
    }

    public final void hideViews() {
        if (this.mInitState) {
            invokeAfterBind(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager.hideViews.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IViewsService iViewsService = FlashViewsManager.this.mViewServices;
                    if (iViewsService == null) {
                        return Integer.valueOf(Log.e("FlashViews", "service already bind but is null."));
                    }
                    iViewsService.hideViews(FlashViewsManager.this.mViewsSession);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final boolean isBinding() {
        return this.mInitState && this.mIsBind;
    }

    public final void requestFocus() {
        if (this.mInitState) {
            invokeAfterBind(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager.requestFocus.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IViewsService iViewsService = FlashViewsManager.this.mViewServices;
                    return iViewsService != null ? Boolean.valueOf(iViewsService.requestFocus(FlashViewsManager.this.mViewsSession)) : Integer.valueOf(Log.e("FlashViews", "service already bind but is null."));
                }
            });
        }
    }

    @Deprecated
    public final FlashViewsManager setButtonBg(int i, Drawable drawable) {
        return setButtonImage(i, drawable);
    }

    public final FlashViewsManager setButtonColor(int i, int i2) {
        if (this.mInitState) {
            addViewAction(new ButtonColorAction(i, i2));
            return this;
        }
        StringBuilder sb = new StringBuilder("serve is not init, setButtonColor(");
        sb.append(Companion.convertToName(i));
        sb.append(", ");
        sb.append(i2);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setButtonContent(int i, String str) {
        if (!this.mInitState) {
            StringBuilder sb = new StringBuilder("service is not init, setButtonContent(");
            sb.append(Companion.convertToName(i));
            sb.append(", ");
            sb.append(str);
            ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
            return this;
        }
        if (str.length() <= 32) {
            addViewAction(new TextAction(i, str));
            return this;
        }
        StringBuilder sb2 = new StringBuilder("setButtonContent(");
        sb2.append(Companion.convertToName(i));
        sb2.append(", ");
        sb2.append(str);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb2, ") failed, for text over length!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setButtonContentColor(int i, int i2) {
        if (this.mInitState) {
            addViewAction(new TextColorAction(i, i2));
            return this;
        }
        StringBuilder sb = new StringBuilder("service is not init, setButtonContentColor(");
        sb.append(Companion.convertToName(i));
        sb.append(", ");
        sb.append(i2);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setButtonImage(int i, Bitmap bitmap) {
        if (!this.mInitState) {
            Log.w("FlashViews", "service is not init, setButtonImage(" + Companion.convertToName(i) + ", bitmap) failed!");
            return this;
        }
        if (bitmap == null) {
            addViewAction(new BitmapResAction(i, null));
            return this;
        }
        Companion companion = Companion;
        if (companion.checkBitmapSize(bitmap)) {
            addViewAction(new BitmapResAction(i, bitmap));
            return this;
        }
        Log.w("FlashViews", "Bitmap is invalid for oversize, setButtonImage(" + companion.convertToName(i) + ", bitmap) failed!");
        return this;
    }

    public final FlashViewsManager setContent(String str) {
        if (!this.mInitState) {
            ConstraintSet$$ExternalSyntheticOutline0.m("service is not init, setContentText(", str, ") failed!", "FlashViews");
            return this;
        }
        if (str.length() > 32) {
            ConstraintSet$$ExternalSyntheticOutline0.m("setContentText(", str, ") failed, for text over length!", "FlashViews");
            return this;
        }
        addViewAction(new TextAction(6, str));
        return this;
    }

    public final FlashViewsManager setContentColor(int i) {
        if (this.mInitState) {
            addViewAction(new TextColorAction(6, i));
            return this;
        }
        ChildHelper$$ExternalSyntheticOutline0.m(i, "service is not init, setContentColor(", ") failed!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setData(final Bundle bundle) {
        if (this.mInitState) {
            invokeAfterBind(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager.setData.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    try {
                        IViewsService iViewsService = FlashViewsManager.this.mViewServices;
                        if (iViewsService == null) {
                            return Integer.valueOf(Log.e("FlashViews", "wtf, service already bind but is a null bind?"));
                        }
                        iViewsService.setData(FlashViewsManager.this.mViewsSession, bundle);
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        return Integer.valueOf(Log.e("FlashViews", "setData failed for: " + e));
                    }
                }
            });
            return this;
        }
        Log.w("FlashViews", "service is not init, setData(" + bundle + ".toString()) failed!");
        return this;
    }

    public final FlashViewsManager setLargeBackgroundColor(int i) {
        if (this.mInitState) {
            addViewAction(new ButtonColorAction(4, i));
            return this;
        }
        ChildHelper$$ExternalSyntheticOutline0.m(i, "service is not init, setLargeBackgroundColor(", ") failed!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setLargeImage(Bitmap bitmap) {
        if (!this.mInitState) {
            Log.w("FlashViews", "service is not init, setLargeImage failed!");
            return this;
        }
        if (bitmap == null) {
            addViewAction(new BitmapResAction(4, null));
            return this;
        }
        Companion companion = Companion;
        if (companion.checkBitmapSize(bitmap)) {
            addViewAction(new BitmapResAction(4, bitmap));
            return this;
        }
        Log.w("FlashViews", "Bitmap is invalid for oversize, setLargeImage(" + companion.convertToName(4) + ") failed!");
        return this;
    }

    public final FlashViewsManager setOnClickListener(int i, IViewClickListener iViewClickListener) {
        if (!this.mInitState) {
            StringBuilder sb = new StringBuilder("service is not init, setOnClickListener(");
            sb.append(Companion.convertToName(i));
            sb.append(", ");
            sb.append(iViewClickListener);
            ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
            return this;
        }
        synchronized (this.mViewEventLock) {
            Companion.ViewEvent viewEvent = this.mViewEvents.get(Integer.valueOf(i));
            HashMap<Integer, Companion.ViewEvent> map = this.mViewEvents;
            if (viewEvent != null) {
                map.put(Integer.valueOf(i), new Companion.ViewEvent(1, iViewClickListener));
                return this;
            }
            map.put(Integer.valueOf(i), new Companion.ViewEvent(1, iViewClickListener));
            addViewAction(new OnClickAction(i, 1));
            return this;
        }
    }

    public final void setResultCallback(ResultCallback resultCallback) {
        this.mResultCallback = resultCallback;
    }

    public final FlashViewsManager setReturnActivity(final Intent intent) {
        if (this.mInitState) {
            invokeAfterBind(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager.setReturnActivity.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    try {
                        IViewsService iViewsService = FlashViewsManager.this.mViewServices;
                        if (iViewsService == null) {
                            return Integer.valueOf(Log.e("FlashViews", "wtf, service already bind but is a null bind?"));
                        }
                        iViewsService.setReturnActivity(FlashViewsManager.this.mViewsSession, intent);
                        return Unit.INSTANCE;
                    } catch (Exception e) {
                        return Integer.valueOf(Log.e("FlashViews", "setReturnActivity failed for: " + e));
                    }
                }
            });
            return this;
        }
        Log.w("FlashViews", "service is not init, setReturnActivity(" + intent + ") failed!");
        return this;
    }

    public final FlashViewsManager setSmallImage(Bitmap bitmap) {
        if (!this.mInitState) {
            Log.w("FlashViews", "service is not init, setSmallImage failed!");
            return this;
        }
        if (bitmap == null) {
            addViewAction(new BitmapResAction(3, bitmap));
            return this;
        }
        Companion companion = Companion;
        if (companion.checkBitmapSize(bitmap)) {
            addViewAction(new BitmapResAction(3, bitmap));
            return this;
        }
        Log.w("FlashViews", "Bitmap is invalid for oversize, setSmallImage(" + companion.convertToName(3) + ") failed!");
        return this;
    }

    public final FlashViewsManager setTitle(String str) {
        if (!this.mInitState) {
            ConstraintSet$$ExternalSyntheticOutline0.m("service is not init, setTitle(", str, ") failed!", "FlashViews");
            return this;
        }
        if (str.length() > 16) {
            ConstraintSet$$ExternalSyntheticOutline0.m("setTitle(", str, ") failed, for text over length!", "FlashViews");
            return this;
        }
        addViewAction(new TextAction(5, str));
        return this;
    }

    public final FlashViewsManager setTitleColor(int i) {
        if (this.mInitState) {
            addViewAction(new TextColorAction(5, i));
            return this;
        }
        ChildHelper$$ExternalSyntheticOutline0.m(i, "service is not init, setTitleColor(", ") failed!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setViewVisibility(int i, int i2) {
        if (this.mInitState) {
            addViewAction(new ViewVisibilityAction(i, i2));
            return this;
        }
        StringBuilder sb = new StringBuilder("service is not init, setViewVisibility(");
        sb.append(Companion.convertToName(i));
        sb.append(", ");
        sb.append(i2);
        ConstraintSet$$ExternalSyntheticOutline0.m(sb, ") failed!", "FlashViews");
        return this;
    }

    public final FlashViewsManager setWinBackgroundColor(int i) {
        if (this.mInitState) {
            addViewAction(new WinBackgroundColorAction(7, i));
            return this;
        }
        ChildHelper$$ExternalSyntheticOutline0.m(i, "service is not init, setWinBackgroundColor(", ") failed!", "FlashViews");
        return this;
    }

    public final void showViews() {
        if (this.mInitState) {
            invokeAfterBind(new Function0() { // from class: com.oplus.flashbacksdk.FlashViewsManager.showViews.1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IViewsService iViewsService = FlashViewsManager.this.mViewServices;
                    if (iViewsService == null) {
                        return Integer.valueOf(Log.e("FlashViews", "service already bind but is null."));
                    }
                    iViewsService.showViews(FlashViewsManager.this.mViewsSession);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class BitmapResAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private WeakReference<Bitmap> bitmap;

        public BitmapResAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.bitmap = new WeakReference<>(Bitmap.CREATOR.createFromParcel(parcel));
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById;
            if (this.bitmap == null || (viewFindViewById = view.findViewById(i)) == null) {
                return;
            }
            if (viewFindViewById instanceof ImageView) {
                ImageView imageView = (ImageView) viewFindViewById;
                if (imageView.getDrawable() instanceof BitmapDrawable) {
                    Drawable drawable = imageView.getDrawable();
                    if (drawable == null) {
                        ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                        return;
                    }
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    imageView.setImageDrawable(null);
                }
                WeakReference<Bitmap> weakReference = this.bitmap;
                imageView.setImageDrawable(new BitmapDrawable(weakReference != null ? weakReference.get() : null));
                return;
            }
            if (viewFindViewById instanceof TextView) {
                TextView textView = (TextView) viewFindViewById;
                if (textView.getBackground() instanceof BitmapDrawable) {
                    Drawable background = textView.getBackground();
                    if (background == null) {
                        ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                        return;
                    }
                    Bitmap bitmap2 = ((BitmapDrawable) background).getBitmap();
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                    textView.setBackground(null);
                }
                WeakReference<Bitmap> weakReference2 = this.bitmap;
                textView.setBackground(weakReference2 != null ? new BitmapDrawable(weakReference2.get()) : null);
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            Bitmap bitmap;
            StringBuilder sb = new StringBuilder("BitmapAction: id=");
            sb.append(getViewId());
            sb.append(", bitmap=");
            WeakReference<Bitmap> weakReference = this.bitmap;
            sb.append((weakReference == null || (bitmap = weakReference.get()) == null) ? null : Integer.valueOf(bitmap.getByteCount()));
            return sb.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Bitmap bitmap;
            parcel.writeInt(getViewId());
            WeakReference<Bitmap> weakReference = this.bitmap;
            if (weakReference == null || (bitmap = weakReference.get()) == null) {
                return;
            }
            bitmap.writeToParcel(parcel, i);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<BitmapResAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BitmapResAction createFromParcel(Parcel parcel) {
                return new BitmapResAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public BitmapResAction[] newArray(int i) {
                return new BitmapResAction[i];
            }
        }

        public BitmapResAction(int i, Bitmap bitmap) {
            setViewId(i);
            this.bitmap = new WeakReference<>(bitmap);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ButtonColorAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private int color;

        public ButtonColorAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.color = parcel.readInt();
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof Button) {
                    viewFindViewById.setBackgroundColor(this.color);
                } else if (viewFindViewById instanceof ImageView) {
                    viewFindViewById.setBackgroundColor(this.color);
                }
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "ButtonColorAction: id=" + getViewId() + ", color=" + this.color;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeInt(this.color);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<ButtonColorAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ButtonColorAction createFromParcel(Parcel parcel) {
                return new ButtonColorAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ButtonColorAction[] newArray(int i) {
                return new ButtonColorAction[i];
            }
        }

        public ButtonColorAction(int i, int i2) {
            setViewId(i);
            this.color = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnClickAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private int eventTypes;

        public OnClickAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.eventTypes = parcel.readInt();
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
        }

        public final int getEventTypes() {
            return this.eventTypes;
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "OnClickAction: id=" + getViewId() + ", eventTypes=" + this.eventTypes;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeInt(this.eventTypes);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<OnClickAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OnClickAction createFromParcel(Parcel parcel) {
                return new OnClickAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public OnClickAction[] newArray(int i) {
                return new OnClickAction[i];
            }
        }

        public OnClickAction(int i, int i2) {
            setViewId(i);
            this.eventTypes = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class TextAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private String text;

        public TextAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.text = parcel.readString();
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setText(this.text);
                } else if (viewFindViewById instanceof Button) {
                    ((Button) viewFindViewById).setText(this.text);
                }
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "TextAction: id=" + getViewId() + ", text=" + this.text;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeString(this.text);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<TextAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextAction createFromParcel(Parcel parcel) {
                return new TextAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextAction[] newArray(int i) {
                return new TextAction[i];
            }
        }

        public TextAction(int i, String str) {
            setViewId(i);
            this.text = str;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class TextColorAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private int textColor;

        public TextColorAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.textColor = parcel.readInt();
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setTextColor(this.textColor);
                } else if (viewFindViewById instanceof Button) {
                    ((Button) viewFindViewById).setTextColor(this.textColor);
                }
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "TextColorAction: id=" + getViewId() + ", textColor=" + this.textColor;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeInt(this.textColor);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<TextColorAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextColorAction createFromParcel(Parcel parcel) {
                return new TextColorAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextColorAction[] newArray(int i) {
                return new TextColorAction[i];
            }
        }

        public TextColorAction(int i, int i2) {
            setViewId(i);
            this.textColor = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class TextSizeAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private float size;
        private int units;

        public TextSizeAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.units = parcel.readInt();
            this.size = parcel.readFloat();
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof TextView) {
                    ((TextView) viewFindViewById).setTextSize(this.units, this.size);
                } else if (viewFindViewById instanceof Button) {
                    ((Button) viewFindViewById).setTextSize(this.units, this.size);
                }
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "TextSizeAction: id=" + getViewId() + ", units=" + this.units + ", size=" + this.size;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeInt(this.units);
            parcel.writeFloat(this.size);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<TextSizeAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextSizeAction createFromParcel(Parcel parcel) {
                return new TextSizeAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public TextSizeAction[] newArray(int i) {
                return new TextSizeAction[i];
            }
        }

        public TextSizeAction(int i, int i2, float f) {
            setViewId(i);
            this.units = i2;
            this.size = f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ViewVisibilityAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private int visibility;

        public ViewVisibilityAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.visibility = parcel.readInt();
        }

        private static /* synthetic */ void getVisibility$annotations() {
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(this.visibility);
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "ViewVisibilityAction: id=" + getViewId() + ", visibility=" + this.visibility;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeInt(this.visibility);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<ViewVisibilityAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ViewVisibilityAction createFromParcel(Parcel parcel) {
                return new ViewVisibilityAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ViewVisibilityAction[] newArray(int i) {
                return new ViewVisibilityAction[i];
            }
        }

        public ViewVisibilityAction(int i, int i2) {
            setViewId(i);
            this.visibility = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class WinBackgroundColorAction extends Companion.ViewAction {
        public static final CREATOR CREATOR = new CREATOR(null);
        private int color;
        private float cornerRadius = 36.0f;

        public WinBackgroundColorAction(Parcel parcel) {
            setViewId(parcel.readInt());
            this.color = parcel.readInt();
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void apply(View view, int i) {
            View viewFindViewById = view.findViewById(i);
            if (viewFindViewById != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(this.cornerRadius);
                gradientDrawable.setColor(this.color);
                if (viewFindViewById instanceof LinearLayout) {
                    viewFindViewById.setBackground(gradientDrawable);
                } else if (viewFindViewById instanceof RelativeLayout) {
                    viewFindViewById.setBackground(gradientDrawable);
                }
            }
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public boolean needCornerRadius() {
            return true;
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public void setCornerRadius(float f) {
            this.cornerRadius = f;
        }

        @Override // com.oplus.flashbacksdk.FlashViewsManager.Companion.ViewAction
        public String toString() {
            return "WinBackgroundColorAction: id=" + getViewId() + ", color=" + this.color;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(getViewId());
            parcel.writeInt(this.color);
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CREATOR implements Parcelable.Creator<WinBackgroundColorAction> {
            private CREATOR() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WinBackgroundColorAction createFromParcel(Parcel parcel) {
                return new WinBackgroundColorAction(parcel);
            }

            public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public WinBackgroundColorAction[] newArray(int i) {
                return new WinBackgroundColorAction[i];
            }
        }

        public WinBackgroundColorAction(int i, int i2) {
            setViewId(i);
            this.color = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @Retention(RetentionPolicy.SOURCE)
        @interface EventType {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class ViewAction implements Parcelable {
            private int viewId = 6;

            public static /* synthetic */ void getViewId$annotations() {
            }

            public abstract void apply(View view, int i);

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public final int getId() {
                return this.viewId;
            }

            public final int getViewId() {
                return this.viewId;
            }

            public boolean needCornerRadius() {
                return false;
            }

            public void setCornerRadius(float f) {
            }

            public final void setViewId(int i) {
                this.viewId = i;
            }

            public abstract String toString();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class ViewEvent {
            private final int eventType;
            private final IViewClickListener viewClickListener;

            public ViewEvent(int i, IViewClickListener iViewClickListener) {
                this.eventType = i;
                this.viewClickListener = iViewClickListener;
            }

            public final int getEventType() {
                return this.eventType;
            }

            public final IViewClickListener getViewClickListener() {
                return this.viewClickListener;
            }
        }

        private Companion() {
        }

        private final String getAOD_FEATURE() {
            return (String) FlashViewsManager.AOD_FEATURE$delegate.getValue();
        }

        private final String getAOD_SCENE_FEATURE() {
            return (String) FlashViewsManager.AOD_SCENE_FEATURE$delegate.getValue();
        }

        private final String getFEATURE() {
            return (String) FlashViewsManager.FEATURE$delegate.getValue();
        }

        private final String getSETTINGS_FLASH_VIEWS_ENABLE() {
            return (String) FlashViewsManager.SETTINGS_FLASH_VIEWS_ENABLE$delegate.getValue();
        }

        public final boolean checkBitmapSize(Bitmap bitmap) {
            return bitmap.getByteCount() <= FlashViewsManager.BITMAP_MAX_BYTE_COUNT && bitmap.getWidth() <= 650 && bitmap.getHeight() <= 500;
        }

        public final String convertToName(int i) {
            switch (i) {
                case 0:
                    return "ButtonLeft";
                case 1:
                    return "ButtonCenter";
                case 2:
                    return "ButtonRight";
                case 3:
                    return "ImageViewSmall";
                case 4:
                    return "ImageViewLarge";
                case 5:
                    return "TextViewTitle";
                case 6:
                    return "TextViewContent";
                default:
                    return "unknown";
            }
        }

        public final Class<?> convertToView(int i) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                    return Button.class;
                case 3:
                case 4:
                    return ImageView.class;
                case 5:
                case 6:
                    return TextView.class;
                default:
                    return View.class;
            }
        }

        public final boolean isAodSupport(Context context) {
            return (Settings.Secure.getInt(context.getContentResolver(), getAOD_FEATURE(), 0) == 1) && (Settings.Secure.getInt(context.getContentResolver(), getAOD_SCENE_FEATURE(), 0) == 1);
        }

        public final boolean isAppToggleOn(Context context) {
            return (Settings.Secure.getInt(context.getContentResolver(), getFEATURE(), 0) == 1) && (Settings.Secure.getInt(context.getContentResolver(), getSETTINGS_FLASH_VIEWS_ENABLE(), 1) == 1) && (Settings.Secure.getInt(context.getContentResolver(), context.getPackageName(), 1) == 1);
        }

        public final boolean isSupportFlashViews(Context context) {
            return (Settings.Secure.getInt(context.getContentResolver(), getFEATURE(), 0) == 1) && (Settings.Secure.getInt(context.getContentResolver(), getSETTINGS_FLASH_VIEWS_ENABLE(), 1) == 1);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Deprecated
    public final FlashViewsManager setButtonBg(int i, Icon icon) {
        return setButtonImage(i, icon);
    }

    @Deprecated
    public final FlashViewsManager setButtonBg(int i, int i2) {
        return setButtonImage(i, i2);
    }

    @Deprecated
    public final FlashViewsManager setButtonBg(int i, Bitmap bitmap) {
        return setButtonImage(i, bitmap);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private ApplicationInfo applicationInfo;
        private final Context context;
        private FlashViews flashViews;
        private int layoutId;
        private boolean useAppIcon = true;
        private String tag = Tag.COMMON;
        private int target = 1;

        public Builder(Context context) {
            this.context = context;
            this.applicationInfo = context.getApplicationInfo();
        }

        public final FlashViewsManager build() {
            this.flashViews = new FlashViews(this.applicationInfo, this.layoutId, this.target, this.tag);
            Context context = this.context;
            FlashViews flashViews = this.flashViews;
            flashViews.getClass();
            return new FlashViewsManager(context, flashViews, this.useAppIcon, new ResultCallback() { // from class: com.oplus.flashbacksdk.FlashViewsManager$Builder$build$2$1
                @Override // com.oplus.flashbacksdk.FlashViewsManager.ResultCallback
                public void onCreated() {
                }

                @Override // com.oplus.flashbacksdk.FlashViewsManager.ResultCallback
                public void onDestroyed() {
                }
            }, null);
        }

        public final Builder setFlashViewsLayout(int i) {
            this.layoutId = i;
            return this;
        }

        public final Builder setTag(String str) {
            if (str != null) {
                this.tag = str;
            }
            return this;
        }

        public final Builder setUseAppIcon(boolean z) {
            this.useAppIcon = z;
            return this;
        }

        public final Builder showUpon(int i) {
            this.target = Target.INSTANCE.validParameter(i);
            return this;
        }

        public final FlashViewsManager build(ResultCallback resultCallback) {
            this.flashViews = new FlashViews(this.applicationInfo, this.layoutId, this.target, this.tag);
            Context context = this.context;
            FlashViews flashViews = this.flashViews;
            flashViews.getClass();
            return new FlashViewsManager(context, flashViews, this.useAppIcon, resultCallback, null);
        }
    }

    private final FlashViewsManager setTextViewText(int i, CharSequence charSequence) {
        return setTextViewText(i, charSequence.toString());
    }

    public final FlashViewsManager setSmallImage(Icon icon) {
        return setSmallImage(icon.loadDrawable(this.mContext));
    }

    public final FlashViewsManager setLargeImage(Icon icon) {
        return setLargeImage(icon.loadDrawable(this.mContext));
    }

    public final FlashViewsManager setSmallImage(Drawable drawable) {
        return setSmallImage(drawableToBitmap(drawable));
    }

    public /* synthetic */ FlashViewsManager(Context context, FlashViews flashViews, boolean z, ResultCallback resultCallback, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, flashViews, z, resultCallback);
    }

    public final FlashViewsManager setLargeImage(Drawable drawable) {
        return setLargeImage(((BitmapDrawable) drawable).getBitmap());
    }

    public final FlashViewsManager setLargeImage(int i) {
        if (!this.mInitState) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "service is not init, setLargeImage(", ") failed!", "FlashViews");
            return this;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), i);
        if (bitmapDecodeResource != null) {
            return setLargeImage(bitmapDecodeResource);
        }
        ChildHelper$$ExternalSyntheticOutline0.m(i, "setLargeImage but the bitmap by decode ", " is null.", "FlashViews");
        return setLargeImage(bitmapDecodeResource);
    }

    public final FlashViewsManager setSmallImage(int i) {
        if (!this.mInitState) {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "service is not init, setSmallImage(", ") failed!", "FlashViews");
            return this;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.mContext.getResources(), i);
        if (bitmapDecodeResource != null) {
            return setSmallImage(bitmapDecodeResource);
        }
        ChildHelper$$ExternalSyntheticOutline0.m(i, "setSmallImage but the bitmap by decode ", " is null.", "FlashViews");
        return setSmallImage(bitmapDecodeResource);
    }

    public final FlashViewsManager setButtonImage(int i, Icon icon) {
        return setButtonImage(i, icon.loadDrawable(this.mContext));
    }

    public final FlashViewsManager setButtonImage(int i, int i2) {
        return setButtonImage(i, BitmapFactory.decodeResource(this.mContext.getResources(), i2));
    }

    public final FlashViewsManager setButtonImage(int i, Drawable drawable) {
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        if (bitmap == null) {
            bitmap = null;
        }
        return setButtonImage(i, bitmap);
    }

    public final FlashViewsManager setOnClickListener(int i, final Function0 function0) {
        return setOnClickListener(i, new IViewClickListener() { // from class: com.oplus.flashbacksdk.FlashViewsManager.setOnClickListener.1
            @Override // com.oplus.flashbacksdk.IViewClickListener
            public void onClick() {
                function0.invoke();
            }
        });
    }
}
