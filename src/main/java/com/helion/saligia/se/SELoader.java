package com.helion.saligia.se;

import mods.flammpfeil.slashblade.specialeffect.ISpecialEffect;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;

public class SELoader {
    public static ISpecialEffect SEacedia;
    public static ISpecialEffect SEavaritia;
    public static ISpecialEffect SEgula;
    public static ISpecialEffect SEinvidia;
    public static ISpecialEffect SEira;
    public static ISpecialEffect SEluxuria;
    public static ISpecialEffect SEsaligia;
    public static ISpecialEffect SEsuperbia;

    public SELoader() {
        SEacedia = SpecialEffects.register(new SEacedia());
        SEavaritia = SpecialEffects.register(new SEavaritia());
        SEgula = SpecialEffects.register(new SEgula());
        SEinvidia = SpecialEffects.register(new SEinvidia());
        SEira = SpecialEffects.register(new SEira());
        SEluxuria = SpecialEffects.register(new SEluxuria());
        SEsaligia = SpecialEffects.register(new SEsaligia());
        SEsuperbia = SpecialEffects.register(new SEsuperbia());
    }
}