package thread_7;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = 0.07053380174421897;static final double RobotEncoder_0_w_1 = 0.888911652707346;static final double RobotEncoder_0_w_2 = -0.33041830597907973;static final double RobotEncoder_0_w_3 = 0.5130580420107242;static final double RobotEncoder_0_w_4 = -0.38713618839325736;static final double RobotEncoder_0_w_5 = -0.642007381430185;static final double RobotEncoder_0_w_6 = 0.1134872260970492;static final double RobotEncoder_0_w_7 = -0.40418221141004285;static final double RobotEncoder_0_b_0 = 0.5906650852468391;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            