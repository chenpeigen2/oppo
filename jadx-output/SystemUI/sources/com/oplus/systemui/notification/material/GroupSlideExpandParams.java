package com.oplus.systemui.notification.material;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.provider.Settings;
import com.android.systemui.recordissue.IssueRecordingState;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GroupSlideExpandParams {
    private static final String SERVER_NAME = "通知组下滑展开";
    private static final String SETTINGS_KEY_OPLUS_DEBUG_GROUP_SLIDE_EXPAND = "oplus_debug_group_slide_expand";
    private static final String SLIDE_EXPAND_GROUP = "通知组下滑展开";
    public volatile boolean cachedDebugOliveMode;
    public volatile boolean tuningCacheInitialized;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new GroupSlideExpandParams$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final GroupSlideExpandParams getInstance() {
            return (GroupSlideExpandParams) GroupSlideExpandParams.instance$delegate.getValue();
        }

        public final float getSlideExpandThreshold(Context context) {
            GroupSlideExpandParams companion = getInstance();
            if (!companion.cachedDebugOliveMode) {
                return 90.0f;
            }
            if (companion.cachedDebugOliveMode) {
                OliveLinkConnector.INSTANCE.start(context.getApplicationContext(), "通知组下滑展开");
            }
            return new SlideExpandOliveScalarGroup("通知组下滑展开").getSlideExpandThreshold().get().floatValue();
        }

        public final float getSlideExpandVelocityThreshold(Context context) {
            GroupSlideExpandParams companion = getInstance();
            if (!companion.cachedDebugOliveMode) {
                return 1000.0f;
            }
            if (companion.cachedDebugOliveMode) {
                OliveLinkConnector.INSTANCE.start(context.getApplicationContext(), "通知组下滑展开");
            }
            return new SlideExpandOliveScalarGroup("通知组下滑展开").getSlideExpandVelocityThreshold().get().floatValue();
        }

        public final void init(Context context) {
            GroupSlideExpandParams companion = getInstance();
            if (companion.tuningCacheInitialized) {
                return;
            }
            GroupSlideExpandParams$initTuningCache$1 groupSlideExpandParams$initTuningCache$1 = new GroupSlideExpandParams$initTuningCache$1();
            groupSlideExpandParams$initTuningCache$1.this$0 = companion;
            groupSlideExpandParams$initTuningCache$1.$context = context;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnWorkThread(groupSlideExpandParams$initTuningCache$1);
        }

        public final boolean isOliveDebugMode() {
            return getInstance().cachedDebugOliveMode;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public class OliveLinkGroup {
        private final String groupName;
        private final String serverName;

        public OliveLinkGroup(String str, String str2) {
            this.serverName = str;
            this.groupName = str2;
        }

        public final <T extends Number> Scalar safeScalar(String str, T t) {
            return OliveLinkConnector.safeScalar$default(OliveLinkConnector.INSTANCE, this.serverName, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.groupName, IssueRecordingState.TAG_TITLE_DELIMITER, str), this.groupName, t, 16);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class SlideExpandOliveScalarGroup extends OliveLinkGroup {
        private final Scalar slideExpandThreshold;
        private final Scalar slideExpandVelocityThreshold;

        public SlideExpandOliveScalarGroup(String str) {
            super("通知组下滑展开", str);
            this.slideExpandThreshold = safeScalar("下滑展开阈值", Float.valueOf(90.0f));
            this.slideExpandVelocityThreshold = safeScalar("下滑展开速度阈值", Float.valueOf(1000.0f));
        }

        public final Scalar getSlideExpandThreshold() {
            return this.slideExpandThreshold;
        }

        public final Scalar getSlideExpandVelocityThreshold() {
            return this.slideExpandVelocityThreshold;
        }
    }

    public static final void access$refreshTuningEnabled(GroupSlideExpandParams groupSlideExpandParams, Context context) {
        Boolean booleanStrictOrNull;
        String stringForUser = Settings.System.getStringForUser(context.getContentResolver(), SETTINGS_KEY_OPLUS_DEBUG_GROUP_SLIDE_EXPAND, context.getUserId());
        groupSlideExpandParams.cachedDebugOliveMode = (stringForUser == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(stringForUser)) == null) ? false : booleanStrictOrNull.booleanValue();
    }
}
