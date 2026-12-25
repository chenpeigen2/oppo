package com.android.systemui.statusbar.commandline;

import android.util.IndentingPrintWriter;
import java.util.ListIterator;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RequiredSubCommand implements SubCommand, ReadOnlyProperty {
    private final ParseableCommand cmd;
    public boolean handled;
    private final String shortName;
    private final String longName = getCmd().getName();
    private final String description = getCmd().getDescription();
    public boolean validationStatus = true;

    public RequiredSubCommand(ParseableCommand parseableCommand) {
        this.cmd = parseableCommand;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand, com.android.systemui.statusbar.commandline.Describable
    public void describe(IndentingPrintWriter indentingPrintWriter) {
        getCmd().help(indentingPrintWriter);
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand
    public ParseableCommand getCmd() {
        return this.cmd;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand, com.android.systemui.statusbar.commandline.Describable
    public String getDescription() {
        return this.description;
    }

    public final boolean getHandled() {
        return this.handled;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public String getShortName() {
        return this.shortName;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand
    public boolean getValidationStatus() {
        return this.validationStatus;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand, com.android.systemui.statusbar.commandline.Describable, com.android.systemui.statusbar.commandline.CliNamed
    public /* bridge */ /* synthetic */ boolean matches(String str) {
        return super.matches(str);
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand
    public void parseSubCommandArgs(ListIterator<String> listIterator) {
        setValidationStatus(getCmd().getParser().parseAsSubCommand(listIterator));
        this.handled = true;
    }

    public final void setHandled(boolean z) {
        this.handled = z;
    }

    @Override // com.android.systemui.statusbar.commandline.SubCommand
    public void setValidationStatus(boolean z) {
        this.validationStatus = z;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public ParseableCommand getValue(Object obj, KProperty kProperty) {
        return getCmd();
    }
}
