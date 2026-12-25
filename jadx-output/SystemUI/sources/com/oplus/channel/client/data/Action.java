package com.oplus.channel.client.data;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Action {
    public static final String CLICK_ID_KEY = "click_id";
    public static final String CONFIGURATION_LIST_KEY = "configuration_list_key";
    public static final String EXPOSED_STATE_KEY = "exposed_state";
    public static final String EXPOSED_STATE_VALUE_EXPOSED = "exposed";
    public static final String EXPOSED_STATE_VALUE_HIDDEN = "hidden";
    public static final String LIFE_CIRCLE_KEY = "life_circle";
    public static final String LIFE_CIRCLE_VALUE_DESTROY = "destroy";
    public static final String LIFE_CIRCLE_VALUE_PAUSE = "pause";
    public static final String LIFE_CIRCLE_VALUE_START = "start";
    public static final String PUBLISH_CONFIGURATION_LIST = "publish_configuration_list";
    private final int action;
    private final Map<String, String> extraParams;
    private final boolean shouldForceFetch;
    public static final Companion Companion = new Companion(null);
    public static final String LIFE_CIRCLE_VALUE_CREATE = "create";
    private static final Action ACTION_CREATE = new Action(false, 2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_circle", LIFE_CIRCLE_VALUE_CREATE)), 1, null);
    private static final Action ACTION_DESTROY = new Action(false, 2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_circle", "destroy")), 1, null);
    private static final Action ACTION_START = new Action(false, 2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_circle", LIFE_CIRCLE_VALUE_CREATE)), 1, null);
    public static final String LIFE_CIRCLE_VALUE_STOP = "stop";
    private static final Action ACTION_STOP = new Action(false, 2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_circle", LIFE_CIRCLE_VALUE_STOP)), 1, null);
    public static final String LIFE_CIRCLE_VALUE_RESUME = "resume";
    private static final Action ACTION_RESUME = new Action(false, 2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_circle", LIFE_CIRCLE_VALUE_RESUME)), 1, null);
    private static final Action ACTION_PAUSE = new Action(false, 2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("life_circle", "pause")), 1, null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ACTION {
        public static final int CLICK = 1;
        public static final int CONFIGURATION_LIST = 5;
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final int EXPOSED_STATE = 3;
        public static final int INVALIDATE = 4;
        public static final int LIFE_CIRCLE = 2;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final int CLICK = 1;
            public static final int CONFIGURATION_LIST = 5;
            public static final int EXPOSED_STATE = 3;
            public static final int INVALIDATE = 4;
            public static final int LIFE_CIRCLE = 2;

            private Companion() {
            }
        }
    }

    public Action(boolean z, int i, Map<String, String> map) {
        this.shouldForceFetch = z;
        this.action = i;
        this.extraParams = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Action copy$default(Action action, boolean z, int i, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = action.shouldForceFetch;
        }
        if ((i2 & 2) != 0) {
            i = action.action;
        }
        if ((i2 & 4) != 0) {
            map = action.extraParams;
        }
        return action.copy(z, i, map);
    }

    public final boolean component1() {
        return this.shouldForceFetch;
    }

    public final int component2() {
        return this.action;
    }

    public final Map<String, String> component3() {
        return this.extraParams;
    }

    public final Action copy(boolean z, int i, Map<String, String> map) {
        return new Action(z, i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Action)) {
            return false;
        }
        Action action = (Action) obj;
        return this.shouldForceFetch == action.shouldForceFetch && this.action == action.action && Intrinsics.areEqual(this.extraParams, action.extraParams);
    }

    public final int getAction() {
        return this.action;
    }

    public final Map<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final boolean getShouldForceFetch() {
        return this.shouldForceFetch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.shouldForceFetch;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return this.extraParams.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.action, r0 * 31, 31);
    }

    public String toString() {
        return "Action(shouldForceFetch=" + this.shouldForceFetch + ", action=" + this.action + ", extraParams=" + this.extraParams + ')';
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Action getACTION_CREATE() {
            return Action.ACTION_CREATE;
        }

        public final Action getACTION_DESTROY() {
            return Action.ACTION_DESTROY;
        }

        public final Action getACTION_PAUSE() {
            return Action.ACTION_PAUSE;
        }

        public final Action getACTION_RESUME() {
            return Action.ACTION_RESUME;
        }

        public final Action getACTION_START() {
            return Action.ACTION_START;
        }

        public final Action getACTION_STOP() {
            return Action.ACTION_STOP;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Action(boolean z, int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, i, map);
    }
}
