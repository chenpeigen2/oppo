package com.android.systemui.keyguard.shared.model;

import android.util.Log;
import com.android.compose.animation.scene.ContentKey;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Edge {
    public static final Companion Companion = new Companion();
    private static final StateToState INVALID;
    private static final String TAG = "Edge";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ContentToState extends Edge {
        private final ContentKey from;
        private final KeyguardState to;

        public ContentToState(ContentKey contentKey, KeyguardState keyguardState) {
            this.from = contentKey;
            this.to = keyguardState;
        }

        public final ContentKey component1() {
            return this.from;
        }

        public final KeyguardState component2() {
            return this.to;
        }

        public final ContentToState copy(ContentKey contentKey, KeyguardState keyguardState) {
            return new ContentToState(contentKey, keyguardState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ContentToState)) {
                return false;
            }
            ContentToState contentToState = (ContentToState) obj;
            return Intrinsics.areEqual(this.from, contentToState.from) && this.to == contentToState.to;
        }

        public final ContentKey getFrom() {
            return this.from;
        }

        public final KeyguardState getTo() {
            return this.to;
        }

        public final int hashCode() {
            int iHashCode = this.from.hashCode() * 31;
            KeyguardState keyguardState = this.to;
            return iHashCode + (keyguardState == null ? 0 : keyguardState.hashCode());
        }

        public String toString() {
            return "ContentToState(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateToContent extends Edge {
        private final KeyguardState from;
        private final ContentKey to;

        public StateToContent(KeyguardState keyguardState, ContentKey contentKey) {
            this.from = keyguardState;
            this.to = contentKey;
        }

        public final KeyguardState component1() {
            return this.from;
        }

        public final ContentKey component2() {
            return this.to;
        }

        public final StateToContent copy(KeyguardState keyguardState, ContentKey contentKey) {
            return new StateToContent(keyguardState, contentKey);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StateToContent)) {
                return false;
            }
            StateToContent stateToContent = (StateToContent) obj;
            return this.from == stateToContent.from && Intrinsics.areEqual(this.to, stateToContent.to);
        }

        public final KeyguardState getFrom() {
            return this.from;
        }

        public final ContentKey getTo() {
            return this.to;
        }

        public final int hashCode() {
            KeyguardState keyguardState = this.from;
            return this.to.hashCode() + ((keyguardState == null ? 0 : keyguardState.hashCode()) * 31);
        }

        public String toString() {
            return "StateToContent(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateToState extends Edge {
        private final KeyguardState from;
        private final KeyguardState to;

        public StateToState(KeyguardState keyguardState, KeyguardState keyguardState2) {
            this.from = keyguardState;
            this.to = keyguardState2;
            if (keyguardState == null && keyguardState2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("to and from can't both be null");
                throw null;
            }
        }

        public final KeyguardState component1() {
            return this.from;
        }

        public final KeyguardState component2() {
            return this.to;
        }

        public final StateToState copy(KeyguardState keyguardState, KeyguardState keyguardState2) {
            return new StateToState(keyguardState, keyguardState2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StateToState)) {
                return false;
            }
            StateToState stateToState = (StateToState) obj;
            return this.from == stateToState.from && this.to == stateToState.to;
        }

        public final KeyguardState getFrom() {
            return this.from;
        }

        public final KeyguardState getTo() {
            return this.to;
        }

        public final int hashCode() {
            KeyguardState keyguardState = this.from;
            int iHashCode = (keyguardState == null ? 0 : keyguardState.hashCode()) * 31;
            KeyguardState keyguardState2 = this.to;
            return iHashCode + (keyguardState2 != null ? keyguardState2.hashCode() : 0);
        }

        public String toString() {
            return "StateToState(from=" + this.from + ", to=" + this.to + ")";
        }
    }

    static {
        KeyguardState keyguardState = KeyguardState.UNDEFINED;
        INVALID = new StateToState(keyguardState, keyguardState);
    }

    public static final ContentToState create(ContentKey contentKey) {
        return Companion.create(contentKey);
    }

    public static void verifyValidKeyguardStates(KeyguardState keyguardState, KeyguardState keyguardState2) {
        if (keyguardState != null) {
            keyguardState.mapToSceneContainerState();
        }
        if (keyguardState2 != null) {
            keyguardState2.mapToSceneContainerState();
        }
        KeyguardState keyguardState3 = KeyguardState.UNDEFINED;
        if (keyguardState == keyguardState3 || keyguardState2 == keyguardState3) {
            Log.e(TAG, "UNDEFINED should not be used when scene container is disabled");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ StateToState create$default(Companion companion, KeyguardState keyguardState, KeyguardState keyguardState2, int i) {
            if ((i & 1) != 0) {
                keyguardState = null;
            }
            if ((i & 2) != 0) {
                keyguardState2 = null;
            }
            return companion.create(keyguardState, keyguardState2);
        }

        public final StateToState create() {
            return create$default(this, null, null, 3);
        }

        public final StateToState getINVALID() {
            return Edge.INVALID;
        }

        public final StateToState create(KeyguardState keyguardState) {
            return create$default(this, keyguardState, null, 2);
        }

        public final StateToState create(KeyguardState keyguardState, KeyguardState keyguardState2) {
            return new StateToState(keyguardState, keyguardState2);
        }

        /* renamed from: create, reason: collision with other method in class */
        public final StateToContent m6019create(ContentKey contentKey) {
            return create((KeyguardState) null, contentKey);
        }

        public final StateToContent create(KeyguardState keyguardState, ContentKey contentKey) {
            return new StateToContent(keyguardState, contentKey);
        }

        public final ContentToState create(ContentKey contentKey) {
            return create(contentKey, (KeyguardState) null);
        }

        public final ContentToState create(ContentKey contentKey, KeyguardState keyguardState) {
            return new ContentToState(contentKey, keyguardState);
        }
    }

    public static final ContentToState create(ContentKey contentKey, KeyguardState keyguardState) {
        return Companion.create(contentKey, keyguardState);
    }

    /* renamed from: create, reason: collision with other method in class */
    public static final StateToContent m6018create(ContentKey contentKey) {
        return Companion.m6019create(contentKey);
    }

    public static final StateToContent create(KeyguardState keyguardState, ContentKey contentKey) {
        return Companion.create(keyguardState, contentKey);
    }

    public static final StateToState create() {
        return Companion.create();
    }

    public static final StateToState create(KeyguardState keyguardState) {
        return Companion.create(keyguardState);
    }

    public static final StateToState create(KeyguardState keyguardState, KeyguardState keyguardState2) {
        return Companion.create(keyguardState, keyguardState2);
    }
}
