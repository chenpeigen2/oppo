package com.android.systemui.statusbar.commandline;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MultipleArgParam implements ReadOnlyProperty, Param {
    private final String description;
    private final List<Object> inner = new ArrayList();
    private final String longName;
    public final int numArgs;
    private final String shortName;
    private final ValueParser valueParser;

    public MultipleArgParam(String str, String str2, int i, String str3, ValueParser valueParser) {
        this.longName = str;
        this.shortName = str2;
        this.numArgs = i;
        this.description = str3;
        this.valueParser = valueParser;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable
    public /* bridge */ /* synthetic */ void describe(IndentingPrintWriter indentingPrintWriter) {
        super.describe(indentingPrintWriter);
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable
    public String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.Param
    public int getNumArgs() {
        return this.numArgs;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getShortName() {
        return this.shortName;
    }

    public final ValueParser getValueParser() {
        return this.valueParser;
    }

    @Override // com.android.systemui.statusbar.commandline.Param, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public /* bridge */ /* synthetic */ boolean matches(String str) {
        return super.matches(str);
    }

    @Override // com.android.systemui.statusbar.commandline.Param
    public void parseArgsFromIter(Iterator<String> it) throws Throwable {
        if (!it.hasNext()) {
            throw new ArgParseError(FileProvider$$ExternalSyntheticOutline0.m("no argument provided for ", getShortName()));
        }
        int numArgs = getNumArgs();
        for (int i = 0; i < numArgs; i++) {
            Object objMo5703parseValueIoAF18A = this.valueParser.mo5703parseValueIoAF18A(it.next());
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objMo5703parseValueIoAF18A);
            if (thM10818exceptionOrNullimpl != null) {
                throw thM10818exceptionOrNullimpl;
            }
            this.inner.add(objMo5703parseValueIoAF18A);
        }
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public List<Object> getValue(Object obj, KProperty kProperty) {
        return this.inner;
    }
}
