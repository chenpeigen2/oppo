package com.oplus.systemui.keyguard.oneshot.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OneShotRequest {
    public long id = -1;
    private Mode mode = Mode.INVALID;
    private OneShotRequest next;
    private OneShotRequest prev;
    private Long tsUnlockAnimEnd;
    private Long tsUnlockAnimRelease;
    private Long tsUnlockReady;
    private Long tsUnlockStart;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode INVALID;
        public static final Mode UNLOCK;

        static {
            Mode mode = new Mode("UNLOCK", 0);
            UNLOCK = mode;
            Mode mode2 = new Mode("UNLOCK_INTERRUPT", 1);
            Mode mode3 = new Mode("LOCK", 2);
            Mode mode4 = new Mode("LOCK_INTERRUPT", 3);
            Mode mode5 = new Mode("INVALID", 4);
            INVALID = mode5;
            Mode[] modeArr = {mode, mode2, mode3, mode4, mode5};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    public final long getId() {
        return this.id;
    }

    public final Mode getMode() {
        return this.mode;
    }

    public final OneShotRequest getNext() {
        return this.next;
    }

    public final OneShotRequest getPrev() {
        return this.prev;
    }

    public final Long getTsUnlockAnimEnd() {
        return this.tsUnlockAnimEnd;
    }

    public final Long getTsUnlockAnimRelease() {
        return this.tsUnlockAnimRelease;
    }

    public final Long getTsUnlockReady() {
        return this.tsUnlockReady;
    }

    public final Long getTsUnlockStart() {
        return this.tsUnlockStart;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setMode(Mode mode) {
        this.mode = mode;
    }

    public final void setNext(OneShotRequest oneShotRequest) {
        this.next = oneShotRequest;
    }

    public final void setPrev(OneShotRequest oneShotRequest) {
        this.prev = oneShotRequest;
    }

    public final void setTsUnlockAnimEnd(Long l) {
        this.tsUnlockAnimEnd = l;
    }

    public final void setTsUnlockAnimRelease(Long l) {
        this.tsUnlockAnimRelease = l;
    }

    public final void setTsUnlockReady(Long l) {
        this.tsUnlockReady = l;
    }

    public final void setTsUnlockStart(Long l) {
        this.tsUnlockStart = l;
    }
}
