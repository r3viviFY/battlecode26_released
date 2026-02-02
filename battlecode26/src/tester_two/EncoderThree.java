package tester_two;
            class EncoderThree{
                static final double L3_w_0 = 0.7143426982974828;static final double L3_w_1 = 0.9609025617925249;static final double L3_w_2 = 0.7632456423137679;static final double L3_w_3 = 0.5951411345787743;static final double L3_w_4 = 0.5917465445884635;static final double L3_w_5 = 0.6609366713468761;static final double L3_w_6 = 0.5128444121333802;static final double L3_w_7 = 0.8426085700334967;static final double L3_b_0 = 0.33579266119770623;static double RES154_0;
                // Flatten our input matrix as the input
                public static void activate(double RES4_0,double RES4_1,double RES4_2,double RES4_3,double RES4_4,double RES4_5,double RES4_6,double RES4_7){
                    // The compiled expression
                    double RES153_0 = (RES4_0 * EncoderThree.L3_w_0)+(RES4_1 * EncoderThree.L3_w_1)+(RES4_2 * EncoderThree.L3_w_2)+(RES4_3 * EncoderThree.L3_w_3)+(RES4_4 * EncoderThree.L3_w_4)+(RES4_5 * EncoderThree.L3_w_5)+(RES4_6 * EncoderThree.L3_w_6)+(RES4_7 * EncoderThree.L3_w_7);EncoderThree.RES154_0 = RES153_0 + EncoderThree.L3_b_0;EncoderThree.RES154_0 = Math.tanh(EncoderThree.RES154_0);
                };
            }
            