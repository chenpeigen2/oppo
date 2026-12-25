package com.oplus.systemui.keyguard.oneshot;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.UserHandle;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.observer.AbstractObserver;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotObserver {
    public static final Companion Companion = new Companion();
    private static final String DISABLE_ONE_SHOT_FOR_PICTORIAL_KEY = "disable_one_shot_for_pictorial";
    public static final String KEY_PICTORIAL_AUTO_PLAY = "oplus_customize_pictorial_auto_play";
    private static final String TAG = "OneShotObserver";
    private final Context context;
    public volatile boolean disableOneShotForPictorial = true;
    public volatile boolean isPictorialAutoPlayOn;
    private SharedPreferences pictorialDisableSp;
    private final SharedPreferences.OnSharedPreferenceChangeListener pictorialDisableSpListener;
    public boolean pictorialDisableSpListenerRegistered;
    private final List<AbstractObserver> registeredObservers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OneShotObserver(Context context) {
        this.context = context;
        ArrayList arrayList = new ArrayList();
        this.registeredObservers = arrayList;
        OneShotObserver$pictorialDisableSpListener$1 oneShotObserver$pictorialDisableSpListener$1 = new OneShotObserver$pictorialDisableSpListener$1();
        oneShotObserver$pictorialDisableSpListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pictorialDisableSpListener = oneShotObserver$pictorialDisableSpListener$1;
        if (UserHandle.myUserId() != 0) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(UserHandle.myUserId(), "skip register: non-system user process, userId=", TAG);
            return;
        }
        final OneShotObserver$$ExternalSyntheticLambda0 oneShotObserver$$ExternalSyntheticLambda0 = new OneShotObserver$$ExternalSyntheticLambda0();
        oneShotObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        final Function<String, Uri> systemUri = AbstractObserver.Companion.toSystemUri();
        final OneShotObserver$$ExternalSyntheticLambda1 oneShotObserver$$ExternalSyntheticLambda1 = new OneShotObserver$$ExternalSyntheticLambda1();
        AbstractObserver abstractObserver = new AbstractObserver() { // from class: com.oplus.systemui.keyguard.oneshot.OneShotObserver$registerIntSetting$observer$1
            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public Context getContext() {
                return this.this$0.context;
            }

            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public String getKey() {
                return OneShotObserver.KEY_PICTORIAL_AUTO_PLAY;
            }

            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public Function<String, Uri> getUri() {
                return systemUri;
            }

            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public final void onChange(boolean z) {
                refresh("onChange");
                super.onChange(z);
            }

            @Override // com.oplusos.systemui.common.observer.AbstractObserver
            public final void onRegister(Context context2) {
                super.onRegister(context2);
                refresh("onRegister");
            }

            public final void refresh(String str) {
                int iIntValue = ((Number) oneShotObserver$$ExternalSyntheticLambda1.invoke(this.this$0.context, OneShotObserver.KEY_PICTORIAL_AUTO_PLAY, 0)).intValue();
                oneShotObserver$$ExternalSyntheticLambda0.invoke(Integer.valueOf(iIntValue));
                StringBuilder sb = new StringBuilder("pictorialAutoPlay ");
                sb.append(str);
                sb.append(": raw=");
                OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(iIntValue, "OneShotObserver", sb);
            }
        };
        abstractObserver.register(context, false);
        arrayList.add(abstractObserver);
        initFromSharedPreferences(context);
    }

    public final boolean getDisableOneShotForPictorial() {
        return this.disableOneShotForPictorial;
    }

    public final void initFromSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName(), 0);
        this.pictorialDisableSp = sharedPreferences;
        sharedPreferences.getClass();
        refreshDisableOneShotForPictorial(sharedPreferences, "initFromSharedPreferences");
        if (this.pictorialDisableSpListenerRegistered) {
            return;
        }
        SharedPreferences sharedPreferences2 = this.pictorialDisableSp;
        if (sharedPreferences2 == null) {
            Context context2 = this.context;
            sharedPreferences2 = context2.getSharedPreferences(context2.getPackageName(), 0);
            this.pictorialDisableSp = sharedPreferences2;
        }
        sharedPreferences2.registerOnSharedPreferenceChangeListener(this.pictorialDisableSpListener);
        this.pictorialDisableSpListenerRegistered = true;
        KgdLogUtil.i(TAG, "monitorDisableOneShotForPictorial registered");
    }

    public final void refreshDisableOneShotForPictorial(SharedPreferences sharedPreferences, String str) {
        boolean z = sharedPreferences.contains(DISABLE_ONE_SHOT_FOR_PICTORIAL_KEY) ? sharedPreferences.getBoolean(DISABLE_ONE_SHOT_FOR_PICTORIAL_KEY, true) : true;
        this.disableOneShotForPictorial = z;
        KgdLogUtil.i(TAG, "disableOneShotForPictorial " + str + IssueRecordingState.TAG_TITLE_DELIMITER + z);
    }
}
