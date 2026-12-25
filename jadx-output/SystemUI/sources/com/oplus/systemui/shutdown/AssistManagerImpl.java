package com.oplus.systemui.shutdown;

import android.app.OplusActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.WindowManager;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.navigationbar.otherbusiness.circlesearch.OplusCircleToSearchManagerEx;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shutdown.AssistManagerEx;
import com.oplus.systemui.shutdown.observer.AssistSettingObserver;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.ShutdownFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AssistManagerImpl extends AssistManagerEx {
    private static final String ASSISTANT = "assistant";
    public static final Companion Companion = new Companion();
    private static final String EXTRA_ASSIST_MANAGER_LAUNCH_MODE = "assistant_launch_mode";
    private static final String KEY_ASSIST_STARTED = "op_assist_started";
    private static final String POWER_LONG_PRESS_WITH_ASSISTANT_HINT = "power_long_press_with_assistant_hint";
    private static final String PROP_IS_MONKEY_RUNNING = "oplus.autotest.monkeyRunning";
    private static final String TAG = "AssistManagerImpl";
    private final Lazy assistManager$delegate = LazyKt__LazyJVMKt.lazy(new AssistManagerImpl$$ExternalSyntheticLambda0());
    private final AssistSettingObserver assistSettingObserver;
    private final OplusCircleToSearchManagerEx circleToSearchManager;
    private final Context context;
    public boolean isPowerLongPressWithAssistant;
    private final NavBarHelper navBarHelper;
    private final OpAssistNavigationDialog opAssistNavigationDialog;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AssistManagerLaunchMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AssistManagerLaunchMode[] $VALUES;

        static {
            AssistManagerLaunchMode[] assistManagerLaunchModeArr = {new AssistManagerLaunchMode("UNKNOWN", 0), new AssistManagerLaunchMode("DEFAULT", 1)};
            $VALUES = assistManagerLaunchModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(assistManagerLaunchModeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static AssistManagerLaunchMode valueOf(String str) {
            return (AssistManagerLaunchMode) Enum.valueOf(AssistManagerLaunchMode.class, str);
        }

        public static AssistManagerLaunchMode[] values() {
            return (AssistManagerLaunchMode[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shutdown.AssistManagerImpl$beforeStartAssistInternal$3, reason: invalid class name */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ AssistManagerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Settings.Secure.putIntForUser(this.this$0.getContext().getContentResolver(), AssistManagerImpl.KEY_ASSIST_STARTED, 1, -2);
        }
    }

    public AssistManagerImpl(Context context, NavBarHelper navBarHelper, OplusCircleToSearchManagerEx oplusCircleToSearchManagerEx, ActivityStarter activityStarter) {
        this.context = context;
        this.navBarHelper = navBarHelper;
        this.circleToSearchManager = oplusCircleToSearchManagerEx;
        AssistSettingObserver assistSettingObserver = new AssistSettingObserver(context);
        this.assistSettingObserver = assistSettingObserver;
        OpAssistNavigationDialog opAssistNavigationDialog = new OpAssistNavigationDialog();
        opAssistNavigationDialog.mIsShowing = false;
        opAssistNavigationDialog.mCurrentPage = 0;
        opAssistNavigationDialog.mContext = context;
        opAssistNavigationDialog.mWindowManager = (WindowManager) context.getSystemService("window");
        opAssistNavigationDialog.mActivityStarter = activityStarter;
        this.opAssistNavigationDialog = opAssistNavigationDialog;
        assistSettingObserver.observe();
    }

    private final AssistManager getAssistManager() {
        return (AssistManager) this.assistManager$delegate.getValue();
    }

    @Override // com.android.systemui.shutdown.AssistManagerEx
    public void beforeStartAssistInternal(Bundle bundle, int i, ComponentName componentName, boolean z) {
        List listEmptyList;
        boolean zIsLockDeviceMode = OplusActivityTaskManager.getInstance().isLockDeviceMode();
        Boolean boolValueOf = Boolean.valueOf(zIsLockDeviceMode);
        if (!zIsLockDeviceMode) {
            boolValueOf = null;
        }
        if (boolValueOf != null && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", "AssistManagerImpl-->not startAssist because device is locked");
        }
        if (zIsLockDeviceMode || this.circleToSearchManager.interceptStartAssistInternal(bundle)) {
            return;
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion() && i == 5 && !this.navBarHelper.getLongPressHomeEnabled()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "AssistManagerImpl-->not startAssist because long press home wake assist is disabled");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
            StringBuilder sb = new StringBuilder("legacyInvocationType: ");
            sb.append(i);
            sb.append(" ,assistComponent:");
            sb.append(componentName);
            sb.append(" ,isService : ");
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("AssistManagerImpl-->", "SystemUi--GlobalActions", sb, z);
        }
        ShutdownFeatureOption.INSTANCE.getClass();
        if (ShutdownFeatureOption.isBreenoAsVoiceAssistant() || ShutdownFeatureOption.isPressPowerButtonThreeSecondsToShutDownSupport()) {
            this.isPowerLongPressWithAssistant = false;
            getAssistManager().startAssistInternal(this.context, bundle, componentName, z);
            return;
        }
        this.isPowerLongPressWithAssistant = bundle.getBoolean(POWER_LONG_PRESS_WITH_ASSISTANT_HINT, false);
        boolean z2 = Settings.Secure.getIntForUser(this.context.getContentResolver(), KEY_ASSIST_STARTED, 0, -2) != 0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
            Log.d("SystemUi--GlobalActions", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("LongPressWithAssistant: ", ", assistStarted: ", "AssistManagerImpl-->", this.isPowerLongPressWithAssistant, z2));
        }
        if (!z2 && this.isPowerLongPressWithAssistant && i == 6) {
            if (SystemProperties.getBoolean(PROP_IS_MONKEY_RUNNING, false) || FeatureOption.isAgingVersion() || FeatureOption.isFactoryMode()) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "not start opAssistNavigationDialog because is auto test ", null, 8);
                return;
            }
            OpAssistNavigationDialog opAssistNavigationDialog = this.opAssistNavigationDialog;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            opAssistNavigationDialog.getClass();
            if (LogUtil.getNormalDebug()) {
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_GLOBALACTIONS, "OpAssistNavDialog", new StringBuilder("OpAssistNavigationDialog showDialog mIsShowing:"), opAssistNavigationDialog.mIsShowing);
            }
            ActivityStarter activityStarter = opAssistNavigationDialog.mActivityStarter;
            OpAssistNavigationDialog$$ExternalSyntheticLambda0 opAssistNavigationDialog$$ExternalSyntheticLambda0 = new OpAssistNavigationDialog$$ExternalSyntheticLambda0();
            opAssistNavigationDialog$$ExternalSyntheticLambda0.f$0 = opAssistNavigationDialog;
            opAssistNavigationDialog$$ExternalSyntheticLambda0.f$1 = anonymousClass3;
            VarHandle.storeStoreFence();
            activityStarter.dismissKeyguardThenExecute(opAssistNavigationDialog$$ExternalSyntheticLambda0, null, true);
            return;
        }
        String stringForUser = Settings.Secure.getStringForUser(this.context.getContentResolver(), ASSISTANT, -2);
        if (TextUtils.isEmpty(stringForUser)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
                Log.d("SystemUi--GlobalActions", "AssistManagerImpl-->opAssistPicker is empty!");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("opAssistPicker: ", stringForUser, "AssistManagerImpl-->", "SystemUi--GlobalActions");
        }
        stringForUser.getClass();
        List<String> listSplit = new Regex("/").split(stringForUser, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        if (strArr.length == 2) {
            ComponentName componentName2 = new ComponentName(strArr[0], StringsKt__StringsJVMKt.startsWith(strArr[1], ".", false) ? Bundler$$ExternalSyntheticOutline0.m(strArr[0], strArr[1]) : strArr[1]);
            boolean zEquals = componentName2.equals(getAssistManager().getVoiceInteractorComponentName());
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_GLOBALACTIONS)) {
                Log.d("SystemUi--GlobalActions", "AssistManagerImpl-->".concat("componentName: " + componentName2 + " opIsService: " + zEquals));
            }
            AssistManagerLaunchMode[] assistManagerLaunchModeArr = AssistManagerLaunchMode.$VALUES;
            bundle.putInt(EXTRA_ASSIST_MANAGER_LAUNCH_MODE, 1);
            getAssistManager().startAssistInternal(this.context, bundle, componentName2, zEquals);
        }
    }

    public final Context getContext() {
        return this.context;
    }
}
