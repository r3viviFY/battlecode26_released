package thread_6;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = 0.751258373506873;static final double RobotEncoder_0_w_1 = -0.1660920913093142;static final double RobotEncoder_0_w_2 = -0.18178277380485625;static final double RobotEncoder_0_w_3 = -0.7412839880928005;static final double RobotEncoder_0_w_4 = 0.1709280552975733;static final double RobotEncoder_0_w_5 = 0.6662687238984628;static final double RobotEncoder_0_w_6 = -0.3034147184397569;static final double RobotEncoder_0_w_7 = 0.9598538926682485;static final double RobotEncoder_0_b_0 = -0.04514783451774658;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            