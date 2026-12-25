package com.heytap.accessory.type;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public enum AdvAdditionDataType {
    /* JADX INFO: Fake field, exist only in values array */
    TRANSPARENT(1),
    ABILITY(2),
    /* JADX INFO: Fake field, exist only in values array */
    ACCOUNT(3);

    private final int type;

    AdvAdditionDataType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
