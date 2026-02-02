package implementation_tester;

class Convolution {
    static final double RES2_0 = 0.2909377523683523;
    static final double RES2_1 = 0.9162331277815168;
    static final double RES2_2 = 0.012960867791801167;
    static final double RES2_3 = 0.6019086184860238;
    static final double RES2_4 = 0.7025484045110733;
    static final double RES2_5 = 0.9052254922868874;
    static final double RES2_6 = 0.1750264729640718;
    static final double RES2_7 = 0.7023206319308752;
    static final double RES2_8 = 0.5449712372041198;
    static double RES10_0;
    static double RES10_1;
    static double RES10_2;
    static double RES10_3;
    static double RES10_4;
    static double RES10_5;
    static double RES10_6;
    static double RES10_7;
    static double RES10_8;
    static double RES10_9;
    static double RES10_10;
    static double RES10_11;
    static double RES10_12;
    static double RES10_13;
    static double RES10_14;
    static double RES10_15;
    static double RES10_16;
    static double RES10_17;
    static double RES10_18;
    static double RES10_19;
    static double RES10_20;
    static double RES10_21;
    static double RES10_22;
    static double RES10_23;
    static double RES10_24;
    static double RES10_25;
    static double RES10_26;
    static double RES10_27;
    static double RES10_28;
    static double RES10_29;
    static double RES10_30;
    static double RES10_31;
    static double RES10_32;
    static double RES10_33;
    static double RES10_34;
    static double RES10_35;
    static double RES10_36;
    static double RES10_37;
    static double RES10_38;
    static double RES10_39;
    static double RES10_40;
    static double RES10_41;
    static double RES10_42;
    static double RES10_43;
    static double RES10_44;
    static double RES10_45;
    static double RES10_46;
    static double RES10_47;
    static double RES10_48;

    // Flatten our input matrix as the input
    public static void activate(double RES1_0, double RES1_1, double RES1_2, double RES1_3, double RES1_4,
            double RES1_5, double RES1_6, double RES1_7, double RES1_8, double RES1_9, double RES1_10, double RES1_11,
            double RES1_12, double RES1_13, double RES1_14, double RES1_15, double RES1_16, double RES1_17,
            double RES1_18, double RES1_19, double RES1_20, double RES1_21, double RES1_22, double RES1_23,
            double RES1_24, double RES1_25, double RES1_26, double RES1_27, double RES1_28, double RES1_29,
            double RES1_30, double RES1_31, double RES1_32, double RES1_33, double RES1_34, double RES1_35,
            double RES1_36, double RES1_37, double RES1_38, double RES1_39, double RES1_40, double RES1_41,
            double RES1_42, double RES1_43, double RES1_44, double RES1_45, double RES1_46, double RES1_47,
            double RES1_48, double RES1_49, double RES1_50, double RES1_51, double RES1_52, double RES1_53,
            double RES1_54, double RES1_55, double RES1_56, double RES1_57, double RES1_58, double RES1_59,
            double RES1_60, double RES1_61, double RES1_62, double RES1_63, double RES1_64, double RES1_65,
            double RES1_66, double RES1_67, double RES1_68, double RES1_69, double RES1_70, double RES1_71,
            double RES1_72, double RES1_73, double RES1_74, double RES1_75, double RES1_76, double RES1_77,
            double RES1_78, double RES1_79, double RES1_80) {
        // The compiled expression
        Convolution.RES10_0 = (Convolution.RES2_0 * RES1_0) + (Convolution.RES2_1 * RES1_1)
                + (Convolution.RES2_2 * RES1_2) + (Convolution.RES2_3 * RES1_9) + (Convolution.RES2_4 * RES1_10)
                + (Convolution.RES2_5 * RES1_11) + (Convolution.RES2_6 * RES1_18) + (Convolution.RES2_7 * RES1_19)
                + (Convolution.RES2_8 * RES1_20);
        Convolution.RES10_1 = (Convolution.RES2_0 * RES1_1) + (Convolution.RES2_1 * RES1_2)
                + (Convolution.RES2_2 * RES1_3) + (Convolution.RES2_3 * RES1_10) + (Convolution.RES2_4 * RES1_11)
                + (Convolution.RES2_5 * RES1_12) + (Convolution.RES2_6 * RES1_19) + (Convolution.RES2_7 * RES1_20)
                + (Convolution.RES2_8 * RES1_21);
        Convolution.RES10_2 = (Convolution.RES2_0 * RES1_2) + (Convolution.RES2_1 * RES1_3)
                + (Convolution.RES2_2 * RES1_4) + (Convolution.RES2_3 * RES1_11) + (Convolution.RES2_4 * RES1_12)
                + (Convolution.RES2_5 * RES1_13) + (Convolution.RES2_6 * RES1_20) + (Convolution.RES2_7 * RES1_21)
                + (Convolution.RES2_8 * RES1_22);
        Convolution.RES10_3 = (Convolution.RES2_0 * RES1_3) + (Convolution.RES2_1 * RES1_4)
                + (Convolution.RES2_2 * RES1_5) + (Convolution.RES2_3 * RES1_12) + (Convolution.RES2_4 * RES1_13)
                + (Convolution.RES2_5 * RES1_14) + (Convolution.RES2_6 * RES1_21) + (Convolution.RES2_7 * RES1_22)
                + (Convolution.RES2_8 * RES1_23);
        Convolution.RES10_4 = (Convolution.RES2_0 * RES1_4) + (Convolution.RES2_1 * RES1_5)
                + (Convolution.RES2_2 * RES1_6) + (Convolution.RES2_3 * RES1_13) + (Convolution.RES2_4 * RES1_14)
                + (Convolution.RES2_5 * RES1_15) + (Convolution.RES2_6 * RES1_22) + (Convolution.RES2_7 * RES1_23)
                + (Convolution.RES2_8 * RES1_24);
        Convolution.RES10_5 = (Convolution.RES2_0 * RES1_5) + (Convolution.RES2_1 * RES1_6)
                + (Convolution.RES2_2 * RES1_7) + (Convolution.RES2_3 * RES1_14) + (Convolution.RES2_4 * RES1_15)
                + (Convolution.RES2_5 * RES1_16) + (Convolution.RES2_6 * RES1_23) + (Convolution.RES2_7 * RES1_24)
                + (Convolution.RES2_8 * RES1_25);
        Convolution.RES10_6 = (Convolution.RES2_0 * RES1_6) + (Convolution.RES2_1 * RES1_7)
                + (Convolution.RES2_2 * RES1_8) + (Convolution.RES2_3 * RES1_15) + (Convolution.RES2_4 * RES1_16)
                + (Convolution.RES2_5 * RES1_17) + (Convolution.RES2_6 * RES1_24) + (Convolution.RES2_7 * RES1_25)
                + (Convolution.RES2_8 * RES1_26);
        Convolution.RES10_7 = (Convolution.RES2_0 * RES1_9) + (Convolution.RES2_1 * RES1_10)
                + (Convolution.RES2_2 * RES1_11) + (Convolution.RES2_3 * RES1_18) + (Convolution.RES2_4 * RES1_19)
                + (Convolution.RES2_5 * RES1_20) + (Convolution.RES2_6 * RES1_27) + (Convolution.RES2_7 * RES1_28)
                + (Convolution.RES2_8 * RES1_29);
        Convolution.RES10_8 = (Convolution.RES2_0 * RES1_10) + (Convolution.RES2_1 * RES1_11)
                + (Convolution.RES2_2 * RES1_12) + (Convolution.RES2_3 * RES1_19) + (Convolution.RES2_4 * RES1_20)
                + (Convolution.RES2_5 * RES1_21) + (Convolution.RES2_6 * RES1_28) + (Convolution.RES2_7 * RES1_29)
                + (Convolution.RES2_8 * RES1_30);
        Convolution.RES10_9 = (Convolution.RES2_0 * RES1_11) + (Convolution.RES2_1 * RES1_12)
                + (Convolution.RES2_2 * RES1_13) + (Convolution.RES2_3 * RES1_20) + (Convolution.RES2_4 * RES1_21)
                + (Convolution.RES2_5 * RES1_22) + (Convolution.RES2_6 * RES1_29) + (Convolution.RES2_7 * RES1_30)
                + (Convolution.RES2_8 * RES1_31);
        Convolution.RES10_10 = (Convolution.RES2_0 * RES1_12) + (Convolution.RES2_1 * RES1_13)
                + (Convolution.RES2_2 * RES1_14) + (Convolution.RES2_3 * RES1_21) + (Convolution.RES2_4 * RES1_22)
                + (Convolution.RES2_5 * RES1_23) + (Convolution.RES2_6 * RES1_30) + (Convolution.RES2_7 * RES1_31)
                + (Convolution.RES2_8 * RES1_32);
        Convolution.RES10_11 = (Convolution.RES2_0 * RES1_13) + (Convolution.RES2_1 * RES1_14)
                + (Convolution.RES2_2 * RES1_15) + (Convolution.RES2_3 * RES1_22) + (Convolution.RES2_4 * RES1_23)
                + (Convolution.RES2_5 * RES1_24) + (Convolution.RES2_6 * RES1_31) + (Convolution.RES2_7 * RES1_32)
                + (Convolution.RES2_8 * RES1_33);
        Convolution.RES10_12 = (Convolution.RES2_0 * RES1_14) + (Convolution.RES2_1 * RES1_15)
                + (Convolution.RES2_2 * RES1_16) + (Convolution.RES2_3 * RES1_23) + (Convolution.RES2_4 * RES1_24)
                + (Convolution.RES2_5 * RES1_25) + (Convolution.RES2_6 * RES1_32) + (Convolution.RES2_7 * RES1_33)
                + (Convolution.RES2_8 * RES1_34);
        Convolution.RES10_13 = (Convolution.RES2_0 * RES1_15) + (Convolution.RES2_1 * RES1_16)
                + (Convolution.RES2_2 * RES1_17) + (Convolution.RES2_3 * RES1_24) + (Convolution.RES2_4 * RES1_25)
                + (Convolution.RES2_5 * RES1_26) + (Convolution.RES2_6 * RES1_33) + (Convolution.RES2_7 * RES1_34)
                + (Convolution.RES2_8 * RES1_35);
        Convolution.RES10_14 = (Convolution.RES2_0 * RES1_18) + (Convolution.RES2_1 * RES1_19)
                + (Convolution.RES2_2 * RES1_20) + (Convolution.RES2_3 * RES1_27) + (Convolution.RES2_4 * RES1_28)
                + (Convolution.RES2_5 * RES1_29) + (Convolution.RES2_6 * RES1_36) + (Convolution.RES2_7 * RES1_37)
                + (Convolution.RES2_8 * RES1_38);
        Convolution.RES10_15 = (Convolution.RES2_0 * RES1_19) + (Convolution.RES2_1 * RES1_20)
                + (Convolution.RES2_2 * RES1_21) + (Convolution.RES2_3 * RES1_28) + (Convolution.RES2_4 * RES1_29)
                + (Convolution.RES2_5 * RES1_30) + (Convolution.RES2_6 * RES1_37) + (Convolution.RES2_7 * RES1_38)
                + (Convolution.RES2_8 * RES1_39);
        Convolution.RES10_16 = (Convolution.RES2_0 * RES1_20) + (Convolution.RES2_1 * RES1_21)
                + (Convolution.RES2_2 * RES1_22) + (Convolution.RES2_3 * RES1_29) + (Convolution.RES2_4 * RES1_30)
                + (Convolution.RES2_5 * RES1_31) + (Convolution.RES2_6 * RES1_38) + (Convolution.RES2_7 * RES1_39)
                + (Convolution.RES2_8 * RES1_40);
        Convolution.RES10_17 = (Convolution.RES2_0 * RES1_21) + (Convolution.RES2_1 * RES1_22)
                + (Convolution.RES2_2 * RES1_23) + (Convolution.RES2_3 * RES1_30) + (Convolution.RES2_4 * RES1_31)
                + (Convolution.RES2_5 * RES1_32) + (Convolution.RES2_6 * RES1_39) + (Convolution.RES2_7 * RES1_40)
                + (Convolution.RES2_8 * RES1_41);
        Convolution.RES10_18 = (Convolution.RES2_0 * RES1_22) + (Convolution.RES2_1 * RES1_23)
                + (Convolution.RES2_2 * RES1_24) + (Convolution.RES2_3 * RES1_31) + (Convolution.RES2_4 * RES1_32)
                + (Convolution.RES2_5 * RES1_33) + (Convolution.RES2_6 * RES1_40) + (Convolution.RES2_7 * RES1_41)
                + (Convolution.RES2_8 * RES1_42);
        Convolution.RES10_19 = (Convolution.RES2_0 * RES1_23) + (Convolution.RES2_1 * RES1_24)
                + (Convolution.RES2_2 * RES1_25) + (Convolution.RES2_3 * RES1_32) + (Convolution.RES2_4 * RES1_33)
                + (Convolution.RES2_5 * RES1_34) + (Convolution.RES2_6 * RES1_41) + (Convolution.RES2_7 * RES1_42)
                + (Convolution.RES2_8 * RES1_43);
        Convolution.RES10_20 = (Convolution.RES2_0 * RES1_24) + (Convolution.RES2_1 * RES1_25)
                + (Convolution.RES2_2 * RES1_26) + (Convolution.RES2_3 * RES1_33) + (Convolution.RES2_4 * RES1_34)
                + (Convolution.RES2_5 * RES1_35) + (Convolution.RES2_6 * RES1_42) + (Convolution.RES2_7 * RES1_43)
                + (Convolution.RES2_8 * RES1_44);
        Convolution.RES10_21 = (Convolution.RES2_0 * RES1_27) + (Convolution.RES2_1 * RES1_28)
                + (Convolution.RES2_2 * RES1_29) + (Convolution.RES2_3 * RES1_36) + (Convolution.RES2_4 * RES1_37)
                + (Convolution.RES2_5 * RES1_38) + (Convolution.RES2_6 * RES1_45) + (Convolution.RES2_7 * RES1_46)
                + (Convolution.RES2_8 * RES1_47);
        Convolution.RES10_22 = (Convolution.RES2_0 * RES1_28) + (Convolution.RES2_1 * RES1_29)
                + (Convolution.RES2_2 * RES1_30) + (Convolution.RES2_3 * RES1_37) + (Convolution.RES2_4 * RES1_38)
                + (Convolution.RES2_5 * RES1_39) + (Convolution.RES2_6 * RES1_46) + (Convolution.RES2_7 * RES1_47)
                + (Convolution.RES2_8 * RES1_48);
        Convolution.RES10_23 = (Convolution.RES2_0 * RES1_29) + (Convolution.RES2_1 * RES1_30)
                + (Convolution.RES2_2 * RES1_31) + (Convolution.RES2_3 * RES1_38) + (Convolution.RES2_4 * RES1_39)
                + (Convolution.RES2_5 * RES1_40) + (Convolution.RES2_6 * RES1_47) + (Convolution.RES2_7 * RES1_48)
                + (Convolution.RES2_8 * RES1_49);
        Convolution.RES10_24 = (Convolution.RES2_0 * RES1_30) + (Convolution.RES2_1 * RES1_31)
                + (Convolution.RES2_2 * RES1_32) + (Convolution.RES2_3 * RES1_39) + (Convolution.RES2_4 * RES1_40)
                + (Convolution.RES2_5 * RES1_41) + (Convolution.RES2_6 * RES1_48) + (Convolution.RES2_7 * RES1_49)
                + (Convolution.RES2_8 * RES1_50);
        Convolution.RES10_25 = (Convolution.RES2_0 * RES1_31) + (Convolution.RES2_1 * RES1_32)
                + (Convolution.RES2_2 * RES1_33) + (Convolution.RES2_3 * RES1_40) + (Convolution.RES2_4 * RES1_41)
                + (Convolution.RES2_5 * RES1_42) + (Convolution.RES2_6 * RES1_49) + (Convolution.RES2_7 * RES1_50)
                + (Convolution.RES2_8 * RES1_51);
        Convolution.RES10_26 = (Convolution.RES2_0 * RES1_32) + (Convolution.RES2_1 * RES1_33)
                + (Convolution.RES2_2 * RES1_34) + (Convolution.RES2_3 * RES1_41) + (Convolution.RES2_4 * RES1_42)
                + (Convolution.RES2_5 * RES1_43) + (Convolution.RES2_6 * RES1_50) + (Convolution.RES2_7 * RES1_51)
                + (Convolution.RES2_8 * RES1_52);
        Convolution.RES10_27 = (Convolution.RES2_0 * RES1_33) + (Convolution.RES2_1 * RES1_34)
                + (Convolution.RES2_2 * RES1_35) + (Convolution.RES2_3 * RES1_42) + (Convolution.RES2_4 * RES1_43)
                + (Convolution.RES2_5 * RES1_44) + (Convolution.RES2_6 * RES1_51) + (Convolution.RES2_7 * RES1_52)
                + (Convolution.RES2_8 * RES1_53);
        Convolution.RES10_28 = (Convolution.RES2_0 * RES1_36) + (Convolution.RES2_1 * RES1_37)
                + (Convolution.RES2_2 * RES1_38) + (Convolution.RES2_3 * RES1_45) + (Convolution.RES2_4 * RES1_46)
                + (Convolution.RES2_5 * RES1_47) + (Convolution.RES2_6 * RES1_54) + (Convolution.RES2_7 * RES1_55)
                + (Convolution.RES2_8 * RES1_56);
        Convolution.RES10_29 = (Convolution.RES2_0 * RES1_37) + (Convolution.RES2_1 * RES1_38)
                + (Convolution.RES2_2 * RES1_39) + (Convolution.RES2_3 * RES1_46) + (Convolution.RES2_4 * RES1_47)
                + (Convolution.RES2_5 * RES1_48) + (Convolution.RES2_6 * RES1_55) + (Convolution.RES2_7 * RES1_56)
                + (Convolution.RES2_8 * RES1_57);
        Convolution.RES10_30 = (Convolution.RES2_0 * RES1_38) + (Convolution.RES2_1 * RES1_39)
                + (Convolution.RES2_2 * RES1_40) + (Convolution.RES2_3 * RES1_47) + (Convolution.RES2_4 * RES1_48)
                + (Convolution.RES2_5 * RES1_49) + (Convolution.RES2_6 * RES1_56) + (Convolution.RES2_7 * RES1_57)
                + (Convolution.RES2_8 * RES1_58);
        Convolution.RES10_31 = (Convolution.RES2_0 * RES1_39) + (Convolution.RES2_1 * RES1_40)
                + (Convolution.RES2_2 * RES1_41) + (Convolution.RES2_3 * RES1_48) + (Convolution.RES2_4 * RES1_49)
                + (Convolution.RES2_5 * RES1_50) + (Convolution.RES2_6 * RES1_57) + (Convolution.RES2_7 * RES1_58)
                + (Convolution.RES2_8 * RES1_59);
        Convolution.RES10_32 = (Convolution.RES2_0 * RES1_40) + (Convolution.RES2_1 * RES1_41)
                + (Convolution.RES2_2 * RES1_42) + (Convolution.RES2_3 * RES1_49) + (Convolution.RES2_4 * RES1_50)
                + (Convolution.RES2_5 * RES1_51) + (Convolution.RES2_6 * RES1_58) + (Convolution.RES2_7 * RES1_59)
                + (Convolution.RES2_8 * RES1_60);
        Convolution.RES10_33 = (Convolution.RES2_0 * RES1_41) + (Convolution.RES2_1 * RES1_42)
                + (Convolution.RES2_2 * RES1_43) + (Convolution.RES2_3 * RES1_50) + (Convolution.RES2_4 * RES1_51)
                + (Convolution.RES2_5 * RES1_52) + (Convolution.RES2_6 * RES1_59) + (Convolution.RES2_7 * RES1_60)
                + (Convolution.RES2_8 * RES1_61);
        Convolution.RES10_34 = (Convolution.RES2_0 * RES1_42) + (Convolution.RES2_1 * RES1_43)
                + (Convolution.RES2_2 * RES1_44) + (Convolution.RES2_3 * RES1_51) + (Convolution.RES2_4 * RES1_52)
                + (Convolution.RES2_5 * RES1_53) + (Convolution.RES2_6 * RES1_60) + (Convolution.RES2_7 * RES1_61)
                + (Convolution.RES2_8 * RES1_62);
        Convolution.RES10_35 = (Convolution.RES2_0 * RES1_45) + (Convolution.RES2_1 * RES1_46)
                + (Convolution.RES2_2 * RES1_47) + (Convolution.RES2_3 * RES1_54) + (Convolution.RES2_4 * RES1_55)
                + (Convolution.RES2_5 * RES1_56) + (Convolution.RES2_6 * RES1_63) + (Convolution.RES2_7 * RES1_64)
                + (Convolution.RES2_8 * RES1_65);
        Convolution.RES10_36 = (Convolution.RES2_0 * RES1_46) + (Convolution.RES2_1 * RES1_47)
                + (Convolution.RES2_2 * RES1_48) + (Convolution.RES2_3 * RES1_55) + (Convolution.RES2_4 * RES1_56)
                + (Convolution.RES2_5 * RES1_57) + (Convolution.RES2_6 * RES1_64) + (Convolution.RES2_7 * RES1_65)
                + (Convolution.RES2_8 * RES1_66);
        Convolution.RES10_37 = (Convolution.RES2_0 * RES1_47) + (Convolution.RES2_1 * RES1_48)
                + (Convolution.RES2_2 * RES1_49) + (Convolution.RES2_3 * RES1_56) + (Convolution.RES2_4 * RES1_57)
                + (Convolution.RES2_5 * RES1_58) + (Convolution.RES2_6 * RES1_65) + (Convolution.RES2_7 * RES1_66)
                + (Convolution.RES2_8 * RES1_67);
        Convolution.RES10_38 = (Convolution.RES2_0 * RES1_48) + (Convolution.RES2_1 * RES1_49)
                + (Convolution.RES2_2 * RES1_50) + (Convolution.RES2_3 * RES1_57) + (Convolution.RES2_4 * RES1_58)
                + (Convolution.RES2_5 * RES1_59) + (Convolution.RES2_6 * RES1_66) + (Convolution.RES2_7 * RES1_67)
                + (Convolution.RES2_8 * RES1_68);
        Convolution.RES10_39 = (Convolution.RES2_0 * RES1_49) + (Convolution.RES2_1 * RES1_50)
                + (Convolution.RES2_2 * RES1_51) + (Convolution.RES2_3 * RES1_58) + (Convolution.RES2_4 * RES1_59)
                + (Convolution.RES2_5 * RES1_60) + (Convolution.RES2_6 * RES1_67) + (Convolution.RES2_7 * RES1_68)
                + (Convolution.RES2_8 * RES1_69);
        Convolution.RES10_40 = (Convolution.RES2_0 * RES1_50) + (Convolution.RES2_1 * RES1_51)
                + (Convolution.RES2_2 * RES1_52) + (Convolution.RES2_3 * RES1_59) + (Convolution.RES2_4 * RES1_60)
                + (Convolution.RES2_5 * RES1_61) + (Convolution.RES2_6 * RES1_68) + (Convolution.RES2_7 * RES1_69)
                + (Convolution.RES2_8 * RES1_70);
        Convolution.RES10_41 = (Convolution.RES2_0 * RES1_51) + (Convolution.RES2_1 * RES1_52)
                + (Convolution.RES2_2 * RES1_53) + (Convolution.RES2_3 * RES1_60) + (Convolution.RES2_4 * RES1_61)
                + (Convolution.RES2_5 * RES1_62) + (Convolution.RES2_6 * RES1_69) + (Convolution.RES2_7 * RES1_70)
                + (Convolution.RES2_8 * RES1_71);
        Convolution.RES10_42 = (Convolution.RES2_0 * RES1_54) + (Convolution.RES2_1 * RES1_55)
                + (Convolution.RES2_2 * RES1_56) + (Convolution.RES2_3 * RES1_63) + (Convolution.RES2_4 * RES1_64)
                + (Convolution.RES2_5 * RES1_65) + (Convolution.RES2_6 * RES1_72) + (Convolution.RES2_7 * RES1_73)
                + (Convolution.RES2_8 * RES1_74);
        Convolution.RES10_43 = (Convolution.RES2_0 * RES1_55) + (Convolution.RES2_1 * RES1_56)
                + (Convolution.RES2_2 * RES1_57) + (Convolution.RES2_3 * RES1_64) + (Convolution.RES2_4 * RES1_65)
                + (Convolution.RES2_5 * RES1_66) + (Convolution.RES2_6 * RES1_73) + (Convolution.RES2_7 * RES1_74)
                + (Convolution.RES2_8 * RES1_75);
        Convolution.RES10_44 = (Convolution.RES2_0 * RES1_56) + (Convolution.RES2_1 * RES1_57)
                + (Convolution.RES2_2 * RES1_58) + (Convolution.RES2_3 * RES1_65) + (Convolution.RES2_4 * RES1_66)
                + (Convolution.RES2_5 * RES1_67) + (Convolution.RES2_6 * RES1_74) + (Convolution.RES2_7 * RES1_75)
                + (Convolution.RES2_8 * RES1_76);
        Convolution.RES10_45 = (Convolution.RES2_0 * RES1_57) + (Convolution.RES2_1 * RES1_58)
                + (Convolution.RES2_2 * RES1_59) + (Convolution.RES2_3 * RES1_66) + (Convolution.RES2_4 * RES1_67)
                + (Convolution.RES2_5 * RES1_68) + (Convolution.RES2_6 * RES1_75) + (Convolution.RES2_7 * RES1_76)
                + (Convolution.RES2_8 * RES1_77);
        Convolution.RES10_46 = (Convolution.RES2_0 * RES1_58) + (Convolution.RES2_1 * RES1_59)
                + (Convolution.RES2_2 * RES1_60) + (Convolution.RES2_3 * RES1_67) + (Convolution.RES2_4 * RES1_68)
                + (Convolution.RES2_5 * RES1_69) + (Convolution.RES2_6 * RES1_76) + (Convolution.RES2_7 * RES1_77)
                + (Convolution.RES2_8 * RES1_78);
        Convolution.RES10_47 = (Convolution.RES2_0 * RES1_59) + (Convolution.RES2_1 * RES1_60)
                + (Convolution.RES2_2 * RES1_61) + (Convolution.RES2_3 * RES1_68) + (Convolution.RES2_4 * RES1_69)
                + (Convolution.RES2_5 * RES1_70) + (Convolution.RES2_6 * RES1_77) + (Convolution.RES2_7 * RES1_78)
                + (Convolution.RES2_8 * RES1_79);
        Convolution.RES10_48 = (Convolution.RES2_0 * RES1_60) + (Convolution.RES2_1 * RES1_61)
                + (Convolution.RES2_2 * RES1_62) + (Convolution.RES2_3 * RES1_69) + (Convolution.RES2_4 * RES1_70)
                + (Convolution.RES2_5 * RES1_71) + (Convolution.RES2_6 * RES1_78) + (Convolution.RES2_7 * RES1_79)
                + (Convolution.RES2_8 * RES1_80);
        Convolution.RES10_0 = Math.tanh(Convolution.RES10_0);
        Convolution.RES10_1 = Math.tanh(Convolution.RES10_1);
        Convolution.RES10_2 = Math.tanh(Convolution.RES10_2);
        Convolution.RES10_3 = Math.tanh(Convolution.RES10_3);
        Convolution.RES10_4 = Math.tanh(Convolution.RES10_4);
        Convolution.RES10_5 = Math.tanh(Convolution.RES10_5);
        Convolution.RES10_6 = Math.tanh(Convolution.RES10_6);
        Convolution.RES10_7 = Math.tanh(Convolution.RES10_7);
        Convolution.RES10_8 = Math.tanh(Convolution.RES10_8);
        Convolution.RES10_9 = Math.tanh(Convolution.RES10_9);
        Convolution.RES10_10 = Math.tanh(Convolution.RES10_10);
        Convolution.RES10_11 = Math.tanh(Convolution.RES10_11);
        Convolution.RES10_12 = Math.tanh(Convolution.RES10_12);
        Convolution.RES10_13 = Math.tanh(Convolution.RES10_13);
        Convolution.RES10_14 = Math.tanh(Convolution.RES10_14);
        Convolution.RES10_15 = Math.tanh(Convolution.RES10_15);
        Convolution.RES10_16 = Math.tanh(Convolution.RES10_16);
        Convolution.RES10_17 = Math.tanh(Convolution.RES10_17);
        Convolution.RES10_18 = Math.tanh(Convolution.RES10_18);
        Convolution.RES10_19 = Math.tanh(Convolution.RES10_19);
        Convolution.RES10_20 = Math.tanh(Convolution.RES10_20);
        Convolution.RES10_21 = Math.tanh(Convolution.RES10_21);
        Convolution.RES10_22 = Math.tanh(Convolution.RES10_22);
        Convolution.RES10_23 = Math.tanh(Convolution.RES10_23);
        Convolution.RES10_24 = Math.tanh(Convolution.RES10_24);
        Convolution.RES10_25 = Math.tanh(Convolution.RES10_25);
        Convolution.RES10_26 = Math.tanh(Convolution.RES10_26);
        Convolution.RES10_27 = Math.tanh(Convolution.RES10_27);
        Convolution.RES10_28 = Math.tanh(Convolution.RES10_28);
        Convolution.RES10_29 = Math.tanh(Convolution.RES10_29);
        Convolution.RES10_30 = Math.tanh(Convolution.RES10_30);
        Convolution.RES10_31 = Math.tanh(Convolution.RES10_31);
        Convolution.RES10_32 = Math.tanh(Convolution.RES10_32);
        Convolution.RES10_33 = Math.tanh(Convolution.RES10_33);
        Convolution.RES10_34 = Math.tanh(Convolution.RES10_34);
        Convolution.RES10_35 = Math.tanh(Convolution.RES10_35);
        Convolution.RES10_36 = Math.tanh(Convolution.RES10_36);
        Convolution.RES10_37 = Math.tanh(Convolution.RES10_37);
        Convolution.RES10_38 = Math.tanh(Convolution.RES10_38);
        Convolution.RES10_39 = Math.tanh(Convolution.RES10_39);
        Convolution.RES10_40 = Math.tanh(Convolution.RES10_40);
        Convolution.RES10_41 = Math.tanh(Convolution.RES10_41);
        Convolution.RES10_42 = Math.tanh(Convolution.RES10_42);
        Convolution.RES10_43 = Math.tanh(Convolution.RES10_43);
        Convolution.RES10_44 = Math.tanh(Convolution.RES10_44);
        Convolution.RES10_45 = Math.tanh(Convolution.RES10_45);
        Convolution.RES10_46 = Math.tanh(Convolution.RES10_46);
        Convolution.RES10_47 = Math.tanh(Convolution.RES10_47);
        Convolution.RES10_48 = Math.tanh(Convolution.RES10_48);
    };
}
