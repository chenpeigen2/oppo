package com.coui.appcompat.uiutil;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public enum AnimLevel {
    /* JADX INFO: Fake field, exist only in values array */
    HIGN_END(1),
    MID_END(2),
    /* JADX INFO: Fake field, exist only in values array */
    LOW_END(3),
    /* JADX INFO: Fake field, exist only in values array */
    ULTRA_LOW_END(4);

    private final int mIntValue;

    AnimLevel(int i) {
        this.mIntValue = i;
    }

    public static AnimLevel valueOf(int i) {
        for (AnimLevel animLevel : values()) {
            if (animLevel.getIntValue() == i) {
                return animLevel;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("AnimLevel Invalid int value");
        return null;
    }

    public int getIntValue() {
        return this.mIntValue;
    }
}
