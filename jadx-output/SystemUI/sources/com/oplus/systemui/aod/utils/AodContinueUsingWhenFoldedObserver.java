package com.oplus.systemui.aod.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodContinueUsingWhenFoldedObserver extends ContentObserver {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AodContinueUsingWhenFoldedObserver";
    public static int continueUsingAppsWhenFolded;
    public static int hintState;
    private static AodContinueUsingWhenFoldedObserver instance;
    public static boolean isRegistered;
    private final Context context;
    private final Uri continueUsingUri;
    private final Uri hintMaskUri;
    public final OCDHandler workHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getContinueUsingAppsWhenFolded() {
            return AodContinueUsingWhenFoldedObserver.continueUsingAppsWhenFolded;
        }

        public final int getHintState() {
            return AodContinueUsingWhenFoldedObserver.hintState;
        }

        public final AodContinueUsingWhenFoldedObserver getInstance(Context context, Handler handler) {
            AodContinueUsingWhenFoldedObserver aodContinueUsingWhenFoldedObserver;
            AodContinueUsingWhenFoldedObserver aodContinueUsingWhenFoldedObserver2 = AodContinueUsingWhenFoldedObserver.instance;
            if (aodContinueUsingWhenFoldedObserver2 != null) {
                return aodContinueUsingWhenFoldedObserver2;
            }
            synchronized (this) {
                aodContinueUsingWhenFoldedObserver = AodContinueUsingWhenFoldedObserver.instance;
                if (aodContinueUsingWhenFoldedObserver == null) {
                    aodContinueUsingWhenFoldedObserver = new AodContinueUsingWhenFoldedObserver(context.getApplicationContext(), handler);
                    AodContinueUsingWhenFoldedObserver.instance = aodContinueUsingWhenFoldedObserver;
                }
            }
            return aodContinueUsingWhenFoldedObserver;
        }

        public final AodContinueUsingWhenFoldedObserver initializeAndRegister(Context context, Handler handler) {
            return getInstance(context, handler).register();
        }

        public final void setContinueUsingAppsWhenFolded(int i) {
            AodContinueUsingWhenFoldedObserver.continueUsingAppsWhenFolded = i;
        }

        public final void setHintState(int i) {
            AodContinueUsingWhenFoldedObserver.hintState = i;
        }
    }

    public AodContinueUsingWhenFoldedObserver(Context context, Handler handler) {
        super(handler);
        this.context = context;
        this.continueUsingUri = Settings.System.getUriFor("continue_using_apps_when_folded");
        this.hintMaskUri = Settings.System.getUriFor("hintmask_showing");
        this.workHandler = AodThreadUtil.getsWorkHandler();
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        super.onChange(z, uri);
        OCDHandler oCDHandler = this.workHandler;
        AodContinueUsingWhenFoldedObserver$handleSettingChange$1 aodContinueUsingWhenFoldedObserver$handleSettingChange$1 = new AodContinueUsingWhenFoldedObserver$handleSettingChange$1();
        aodContinueUsingWhenFoldedObserver$handleSettingChange$1.this$0 = this;
        aodContinueUsingWhenFoldedObserver$handleSettingChange$1.$uri = uri;
        VarHandle.storeStoreFence();
        oCDHandler.postDelayed(aodContinueUsingWhenFoldedObserver$handleSettingChange$1, 100L);
    }

    public final AodContinueUsingWhenFoldedObserver register() {
        Object objM10817constructorimpl;
        if (!isRegistered) {
            try {
                ContentResolver contentResolver = this.context.getContentResolver();
                contentResolver.registerContentObserver(this.continueUsingUri, false, this);
                contentResolver.registerContentObserver(this.hintMaskUri, false, this);
                isRegistered = true;
                Uri uri = this.continueUsingUri;
                OCDHandler oCDHandler = this.workHandler;
                AodContinueUsingWhenFoldedObserver$handleSettingChange$1 aodContinueUsingWhenFoldedObserver$handleSettingChange$1 = new AodContinueUsingWhenFoldedObserver$handleSettingChange$1();
                aodContinueUsingWhenFoldedObserver$handleSettingChange$1.this$0 = this;
                aodContinueUsingWhenFoldedObserver$handleSettingChange$1.$uri = uri;
                VarHandle.storeStoreFence();
                oCDHandler.postDelayed(aodContinueUsingWhenFoldedObserver$handleSettingChange$1, 100L);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "AodContinueUsingWhenFoldedObserver-->AodContinueUsingWhenFoldedObserver registered successfully");
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                LogUtil.e$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("Failed to register AodContinueUsingWhenFoldedObserver: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
            }
        }
        return this;
    }
}
