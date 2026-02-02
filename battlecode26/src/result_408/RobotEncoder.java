package result_408;
            class RobotEncoder{
                static final double RobotEncoder_0_w_0 = 0.35133063888729166;static final double RobotEncoder_0_w_1 = -0.5825556436845958;static final double RobotEncoder_0_w_2 = 0.8604324978818485;static final double RobotEncoder_0_w_3 = 0.5620453625342683;static final double RobotEncoder_0_w_4 = -0.04356900998395963;static final double RobotEncoder_0_w_5 = -0.15818909707960138;static final double RobotEncoder_0_w_6 = 0.978177698723748;static final double RobotEncoder_0_w_7 = 0.9509898039159819;static final double RobotEncoder_0_b_0 = -0.8669595080249286;static double RES276_0;
                // Flatten our input matrix as the input
                public static void activate(double RobotEncoder_input_0,double RobotEncoder_input_1,double RobotEncoder_input_2,double RobotEncoder_input_3,double RobotEncoder_input_4,double RobotEncoder_input_5,double RobotEncoder_input_6,double RobotEncoder_input_7){
                    // The compiled expression
                    double RES275_0 = (RobotEncoder_input_0 * RobotEncoder.RobotEncoder_0_w_0)+(RobotEncoder_input_1 * RobotEncoder.RobotEncoder_0_w_1)+(RobotEncoder_input_2 * RobotEncoder.RobotEncoder_0_w_2)+(RobotEncoder_input_3 * RobotEncoder.RobotEncoder_0_w_3)+(RobotEncoder_input_4 * RobotEncoder.RobotEncoder_0_w_4)+(RobotEncoder_input_5 * RobotEncoder.RobotEncoder_0_w_5)+(RobotEncoder_input_6 * RobotEncoder.RobotEncoder_0_w_6)+(RobotEncoder_input_7 * RobotEncoder.RobotEncoder_0_w_7);RobotEncoder.RES276_0 = RES275_0 + RobotEncoder.RobotEncoder_0_b_0;RobotEncoder.RES276_0 = Math.tanh(RobotEncoder.RES276_0);
                };
            }
            