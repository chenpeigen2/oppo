package com.android.systemui.dump;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ParsedArgs {
    private String command;
    private String dumpPriority;
    public boolean listOnly;
    public boolean matchAll;
    private final List<String> nonFlagArgs;
    public boolean proto;
    private final String[] rawArgs;
    public int tailLength;

    public ParsedArgs(String[] strArr, List<String> list) {
        this.rawArgs = strArr;
        this.nonFlagArgs = list;
    }

    public final String getCommand() {
        return this.command;
    }

    public final String getDumpPriority() {
        return this.dumpPriority;
    }

    public final boolean getListOnly() {
        return this.listOnly;
    }

    public final boolean getMatchAll() {
        return this.matchAll;
    }

    public final List<String> getNonFlagArgs() {
        return this.nonFlagArgs;
    }

    public final boolean getProto() {
        return this.proto;
    }

    public final String[] getRawArgs() {
        return this.rawArgs;
    }

    public final int getTailLength() {
        return this.tailLength;
    }

    public final void setCommand(String str) {
        this.command = str;
    }

    public final void setDumpPriority(String str) {
        this.dumpPriority = str;
    }

    public final void setListOnly(boolean z) {
        this.listOnly = z;
    }

    public final void setMatchAll(boolean z) {
        this.matchAll = z;
    }

    public final void setProto(boolean z) {
        this.proto = z;
    }

    public final void setTailLength(int i) {
        this.tailLength = i;
    }
}
