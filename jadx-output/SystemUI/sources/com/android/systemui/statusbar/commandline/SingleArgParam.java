package com.android.systemui.statusbar.commandline;

import java.util.Iterator;
import kotlin.reflect.KProperty;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleArgParam extends UnaryParamBase {
    private final String description;
    private final String longName;
    public final int numArgs;
    private final String shortName;
    private final ValueParser valueParser;

    public SingleArgParam(String str, String str2, String str3, ValueParser valueParser) {
        super(new MultipleArgParam(str, str2, 1, str3, valueParser));
        this.longName = str;
        this.shortName = str2;
        this.description = str3;
        this.valueParser = valueParser;
        this.numArgs = 1;
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable
    public String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, com.android.systemui.statusbar.commandline.Param
    public int getNumArgs() {
        return this.numArgs;
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getShortName() {
        return this.shortName;
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, kotlin.properties.ReadOnlyProperty
    public Object getValue(Object obj, KProperty kProperty) {
        if (getHandled()) {
            return getWrapped().getValue(obj, kProperty).get(0);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Attempt to read property before parse() has executed");
        return null;
    }

    public final ValueParser getValueParser() {
        return this.valueParser;
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public /* bridge */ /* synthetic */ boolean matches(String str) {
        return super.matches(str);
    }

    @Override // com.android.systemui.statusbar.commandline.UnaryParamBase, com.android.systemui.statusbar.commandline.Param
    public void parseArgsFromIter(Iterator<String> it) throws Throwable {
        getWrapped().parseArgsFromIter(it);
        setHandled(true);
    }
}
